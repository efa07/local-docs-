package com.saas.employeefinance.security;

import com.saas.employeefinance.config.SecurityConfig;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.*;
import com.nimbusds.jwt.*;
import java.security.*;
import java.security.interfaces.RSAPublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.time.Instant;
import java.util.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;
import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.client.ExpectedCount.manyTimes;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

class ActiveTenantSecurityTest {
    static final String ISSUER = "https://identity.example.test/realms/erp";
    static final String JWKS = ISSUER + "/protocol/openid-connect/certs";
    static final ActiveTenantProperties SETTINGS = new ActiveTenantProperties(true, ISSUER, JWKS,
            "employee-finance-service", Set.of("EFS_TEST_VIEW"));
    static final RSAKey KEY = key(1);
    JwtDecoder decoder;

    static RSAKey key(int seed) {
        try {
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
            random.setSeed(new byte[]{(byte) seed});
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048, random);
            KeyPair pair = generator.generateKeyPair();
            return new RSAKey.Builder((RSAPublicKey) pair.getPublic())
                    .privateKey((RSAPrivateKey) pair.getPrivate()).keyID("test-key").build();
        } catch (Exception failure) { throw new IllegalStateException(failure); }
    }

    @BeforeEach
    void setup() {
        RestTemplate rest = new RestTemplate();
        MockRestServiceServer.bindTo(rest).build().expect(manyTimes(), requestTo(JWKS))
                .andRespond(withSuccess(new JWKSet(KEY.toPublicJWK()).toString(), MediaType.APPLICATION_JSON));
        decoder = new SecurityConfig().jwtDecoder(SETTINGS,
                new RestTemplateBuilder().additionalCustomizers(template -> template.setRequestFactory(rest.getRequestFactory())));
    }

    static Map<String, Object> claims() {
        Instant now = Instant.now();
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", ISSUER);
        claims.put("sub", "actor-1");
        claims.put("aud", List.of("employee-finance-service"));
        claims.put("iat", Date.from(now.minusSeconds(30)));
        claims.put("exp", Date.from(now.plusSeconds(300)));
        claims.put("nbf", Date.from(now.minusSeconds(30)));
        claims.put("tenant_id", "tenant-A");
        claims.put("efs_roles", List.of("EFS_TEST_VIEW"));
        return claims;
    }

    static String sign(Map<String, Object> claims, RSAKey key) throws Exception {
        JWTClaimsSet.Builder builder = new JWTClaimsSet.Builder();
        claims.forEach(builder::claim);
        SignedJWT jwt = new SignedJWT(new JWSHeader.Builder(JWSAlgorithm.RS256).keyID("test-key").build(),
                builder.build());
        jwt.sign(new RSASSASigner(key));
        return jwt.serialize();
    }

    @Test void acceptsSignedActiveTenantToken() throws Exception {
        Jwt jwt = decoder.decode(sign(claims(), KEY));
        assertThat(jwt.getSubject()).isEqualTo("actor-1");
        assertThat(jwt.getClaimAsString("tenant_id")).isEqualTo("tenant-A");
    }

    static Stream<String> invalidCases() {
        return Stream.of("signature", "issuer", "audience", "expired", "not-before", "subject", "tenant",
                "roles", "multiple-tenants", "malformed-tenant", "malformed-roles", "unknown-role",
                "unscoped-roles", "blank-subject", "numeric-tenant", "mixed-roles", "missing-audience", "missing-exp", "missing-iat", "future-iat",
                "missing-issuer", "numeric-issuer", "numeric-subject", "oversized-subject", "invalid-role-syntax");
    }

    @ParameterizedTest @MethodSource("invalidCases")
    void rejectsInvalidTokens(String scenario) throws Exception {
        Map<String, Object> claims = claims();
        switch (scenario) {
            case "issuer" -> claims.put("iss", "https://wrong.example.test");
            case "audience" -> claims.put("aud", List.of("wrong"));
            case "expired" -> { claims.put("iat", Date.from(Instant.now().minusSeconds(600)));
                claims.put("exp", Date.from(Instant.now().minusSeconds(300))); }
            case "not-before" -> claims.put("nbf", Date.from(Instant.now().plusSeconds(600)));
            case "missing-issuer" -> claims.remove("iss");
            case "numeric-issuer" -> claims.put("iss", 12);
            case "numeric-subject" -> claims.put("sub", 12);
            case "oversized-subject" -> claims.put("sub", "😀".repeat(256));
            case "invalid-role-syntax" -> claims.put("efs_roles", List.of("EFS_TEST_VIEW "));
            case "blank-subject" -> claims.put("sub", " ");
            case "numeric-tenant" -> claims.put("tenant_id", 42);
            case "mixed-roles" -> claims.put("efs_roles", List.of("EFS_TEST_VIEW", 42));
            case "missing-audience" -> claims.remove("aud");
            case "subject" -> claims.remove("sub");
            case "tenant" -> claims.remove("tenant_id");
            case "roles" -> claims.remove("efs_roles");
            case "multiple-tenants" -> claims.put("tenant_id", List.of("tenant-A", "tenant-B"));
            case "malformed-tenant" -> claims.put("tenant_id", " tenant-A ");
            case "malformed-roles" -> claims.put("efs_roles", "EFS_TEST_VIEW");
            case "unknown-role" -> claims.put("efs_roles", List.of("ADMIN"));
            case "unscoped-roles" -> { claims.remove("efs_roles"); claims.put("resource_access",
                    Map.of("employee-finance-service", Map.of("roles", List.of("EFS_TEST_VIEW")))); }
            case "missing-exp" -> claims.remove("exp");
            case "missing-iat" -> claims.remove("iat");
            case "future-iat" -> claims.put("iat", Date.from(Instant.now().plusSeconds(60)));
            default -> { }
        }
        String token;
        if (scenario.equals("numeric-subject") || scenario.equals("numeric-issuer")) {
            String field = scenario.equals("numeric-subject") ? "sub" : "iss";
            var json = new com.fasterxml.jackson.databind.ObjectMapper();
            var payload = (com.fasterxml.jackson.databind.node.ObjectNode) json.readTree(
                    SignedJWT.parse(sign(claims(), KEY)).getPayload().toString());
            payload.put(field, 12);
            token = signPayload(payload.toString());
        } else {
            token = sign(claims, scenario.equals("signature") ? key(2) : KEY);
        }
        assertThatThrownBy(() -> decoder.decode(token)).isInstanceOf(JwtException.class);
    }

    @Test void missingOrInvalidConfigurationFailsClosedWithoutNetwork() {
        for (var settings : List.of(
                new ActiveTenantProperties(false, ISSUER, JWKS, SETTINGS.audience(), SETTINGS.recognizedRoles()),
                new ActiveTenantProperties(true, ISSUER, "http://untrusted", SETTINGS.audience(), SETTINGS.recognizedRoles()),
                new ActiveTenantProperties(true, null, null, null, Set.of()))) {
            JwtDecoder closed = new SecurityConfig().jwtDecoder(settings, new RestTemplateBuilder());
            assertThatThrownBy(() -> closed.decode("anything")).isInstanceOf(BadJwtException.class);
        }
    }

    @Test void unavailableJwksRejectsTokenWithoutPreventingDecoderCreation() throws Exception {
        RestTemplate rest = new RestTemplate();
        MockRestServiceServer.bindTo(rest).build().expect(manyTimes(), requestTo(JWKS)).andRespond(withServerError());
        JwtDecoder unavailable = new SecurityConfig().jwtDecoder(SETTINGS,
                new RestTemplateBuilder().additionalCustomizers(template -> template.setRequestFactory(rest.getRequestFactory())));
        String token = sign(claims(), KEY);
        assertThatThrownBy(() -> unavailable.decode(token)).isInstanceOf(JwtException.class);
    }

    @Test void preservesRawIssuerAndSubjectThroughVerifiedBearerAuthentication() throws Exception {
        String prefix = "https://IDENTITY.example.test:0443/a%2f/";
        String issuer = prefix + "x".repeat(2048 - prefix.length());
        String subject = " e\u0301 😀 ";
        var settings = new ActiveTenantProperties(true, issuer, JWKS, SETTINGS.audience(), SETTINGS.recognizedRoles());
        RestTemplate rest = new RestTemplate();
        MockRestServiceServer.bindTo(rest).build().expect(manyTimes(), requestTo(JWKS))
                .andRespond(withSuccess(new JWKSet(KEY.toPublicJWK()).toString(), MediaType.APPLICATION_JSON));
        var exactDecoder = new SecurityConfig().jwtDecoder(settings, new RestTemplateBuilder()
                .additionalCustomizers(template -> template.setRequestFactory(rest.getRequestFactory())));
        var manager = TenantSecurityContext.bearerAuthenticationManager(exactDecoder);
        var claims = claims();
        claims.put("iss", issuer);
        claims.put("sub", subject);
        var authentication = manager.authenticate(new org.springframework.security.oauth2.server.resource
                .authentication.BearerTokenAuthenticationToken(sign(claims, KEY)));
        var context = TenantSecurityContext.from(authentication);
        assertThat(context.identity()).isEqualTo(new ActorIdentity(issuer, subject));
        assertThat(context.tenantId()).isEqualTo("tenant-A");
        assertThat(authentication.toString()).doesNotContain(issuer, subject, context.tenantId());
        assertThat(context.identity().toString()).doesNotContain(issuer, subject);
        claims.put("iss", issuer.replace("IDENTITY", "identity"));
        assertThatThrownBy(() -> exactDecoder.decode(sign(claims, KEY))).isInstanceOf(JwtException.class);
    }

    @Test void rejectsDuplicateSignedIdentityClaims() throws Exception {
        String valid = sign(claims(), KEY);
        assertThat(decoder.decode(valid).getSubject()).isEqualTo("actor-1");
        String json = SignedJWT.parse(valid).getPayload().toString();
        String duplicate = signPayload(json.substring(0, json.length() - 1) + ",\"sub\":\"second\"}");
        assertThatThrownBy(() -> decoder.decode(duplicate)).isInstanceOf(BadJwtException.class);
    }

    private static String signPayload(String json) throws Exception {
        var signed = new JWSObject(new JWSHeader.Builder(JWSAlgorithm.RS256).keyID("test-key").build(),
                new Payload(json));
        signed.sign(new RSASSASigner(KEY));
        return signed.serialize();
    }

    @Test void explicitContextCannotBeResolvedFromUnauthenticatedTask() {
        assertThatThrownBy(() -> TenantSecurityContext.from(null)).isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        var context = new TenantSecurityContext("A", "actor", ISSUER, Set.of("EFS_TEST_VIEW"));
        assertThatThrownBy(() -> context.roles().add("ADMIN")).isInstanceOf(UnsupportedOperationException.class);
        context.requireRole("EFS_TEST_VIEW");
        var fabricated = org.springframework.security.authentication.UsernamePasswordAuthenticationToken.authenticated(
                context, null, List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("EFS_TEST_VIEW")));
        assertThatThrownBy(() -> TenantSecurityContext.from(fabricated))
                .isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
        SecurityContextHolder.getContext().setAuthentication(fabricated);
        try {
            assertThatThrownBy(() -> com.saas.employeefinance.control.ControlGuard.actor(context))
                    .isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
        } finally {
            SecurityContextHolder.clearContext();
        }
        assertThatThrownBy(() -> context.requireRole("ADMIN")).isInstanceOf(org.springframework.security.access.AccessDeniedException.class);
    }
}
