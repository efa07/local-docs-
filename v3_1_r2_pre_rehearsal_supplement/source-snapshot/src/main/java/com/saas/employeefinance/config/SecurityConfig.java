package com.saas.employeefinance.config;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.StreamReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saas.employeefinance.audit.RequestTraceFilter;
import com.saas.employeefinance.security.ActiveTenantClaims;
import com.saas.employeefinance.security.ActiveTenantProperties;
import com.saas.employeefinance.security.TenantSecurityContext;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.interfaces.RSAPublicKey;
import java.time.Duration;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.BadJwtException;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.JwtTimestampValidator;
import org.springframework.security.oauth2.jwt.MappedJwtClaimSetConverter;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableConfigurationProperties(ActiveTenantProperties.class)
public class SecurityConfig {
    private static final Set<String> LOCAL_PROFILES = Set.of("local", "test");
    private static final String SYNTHETIC_ENABLED = "efs.security.synthetic-identity-enabled";
    private static final ObjectMapper TOKEN_JSON = new ObjectMapper(JsonFactory.builder()
            .enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION).build())
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    /** There is no provider of this key in the application artifact. */
    public record SyntheticIdentityVerificationKey(RSAPublicKey publicKey) {
        public SyntheticIdentityVerificationKey {
            Objects.requireNonNull(publicKey);
        }
    }

    @Bean
    JwtDecoder configuredJwtDecoder(ActiveTenantProperties properties, RestTemplateBuilder builder,
                                    Environment environment, ObjectProvider<SyntheticIdentityVerificationKey> fixtureKey) {
        if (!environment.getProperty(SYNTHETIC_ENABLED, Boolean.class, false)) {
            return jwtDecoder(properties, builder);
        }

        String[] profiles = environment.getActiveProfiles();
        if (profiles.length == 0 || !Arrays.stream(profiles).allMatch(LOCAL_PROFILES::contains)) {
            throw new IllegalStateException("Synthetic identity requires only explicit local or test profiles");
        }
        if (!"127.0.0.1".equals(environment.getProperty("server.address"))
                || environment.containsProperty("management.server.port")) {
            throw new IllegalStateException("Synthetic identity requires a loopback server with no management listener override");
        }
        var key = fixtureKey.getIfAvailable();
        if (key == null || !properties.validAudienceAndRoles()) {
            throw new IllegalStateException("Synthetic identity requires an explicit test-classpath key, audience and role allowlist");
        }
        var fixtureProperties = new ActiveTenantProperties(false, ActiveTenantProperties.LOCAL_FIXTURE_ISSUER, null,
                properties.audience(), properties.recognizedRoles());
        return validatedDecoder(NimbusJwtDecoder.withPublicKey(key.publicKey())
                .signatureAlgorithm(SignatureAlgorithm.RS256).build(), fixtureProperties);
    }

    public JwtDecoder jwtDecoder(ActiveTenantProperties properties, RestTemplateBuilder builder) {
        if (!properties.configured()) {
            return token -> { throw new BadJwtException("Active-tenant issuer is not configured"); };
        }
        var decoder = NimbusJwtDecoder.withJwkSetUri(properties.jwksUri())
                .jwsAlgorithm(SignatureAlgorithm.RS256)
                .restOperations(builder.setConnectTimeout(Duration.ofSeconds(3))
                        .setReadTimeout(Duration.ofSeconds(3)).build())
                .build();
        return validatedDecoder(decoder, properties);
    }

    private static JwtDecoder validatedDecoder(NimbusJwtDecoder decoder, ActiveTenantProperties properties) {
        var standard = MappedJwtClaimSetConverter.withDefaults(Map.of());
        decoder.setClaimSetConverter(claims -> {
            var converted = new HashMap<>(standard.convert(claims));
            // The validator compares original signed strings, without URL formatting or claim coercion.
            for (String field : Set.of("iss", "sub", "aud", "tenant_id", "efs_roles")) {
                converted.put(field, claims.get(field));
            }
            return converted;
        });
        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
                new JwtTimestampValidator(Duration.ZERO), new ActiveTenantClaims(properties)));
        return token -> {
            try {
                String[] parts = token.split("\\.", -1);
                if (parts.length != 3 || !strictJson(parts[0]).isObject()) {
                    throw new BadJwtException("Invalid active-tenant token");
                }
                JsonNode claims = strictJson(parts[1]);
                if (!claims.isObject() || !claims.path("iss").isTextual() || !claims.path("sub").isTextual()) {
                    throw new BadJwtException("Invalid active-tenant token");
                }
                var jwt = decoder.decode(token);
                if (!claims.path("iss").textValue().equals(jwt.getClaims().get("iss"))
                        || !claims.path("sub").textValue().equals(jwt.getClaims().get("sub"))) {
                    throw new BadJwtException("Invalid active-tenant token");
                }
                return jwt;
            } catch (IOException | IllegalArgumentException | JwtException invalid) {
                // Do not disclose untrusted claim text, JWT contents or upstream diagnostics to the caller.
                throw new BadJwtException("Invalid active-tenant token");
            }
        };
    }

    private static JsonNode strictJson(String segment) throws IOException {
        var bytes = ByteBuffer.wrap(Base64.getUrlDecoder().decode(segment));
        String json = StandardCharsets.UTF_8.newDecoder().decode(bytes).toString();
        return Objects.requireNonNullElse(TOKEN_JSON.readTree(json),
                com.fasterxml.jackson.databind.node.MissingNode.getInstance());
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, JwtDecoder decoder) throws Exception {
        var authenticationManager = TenantSecurityContext.bearerAuthenticationManager(decoder);
        return http
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .requestCache(cache -> cache.disable())
                .addFilterAfter(new RequestTraceFilter.IdentityCaptureFilter(), BearerTokenAuthenticationFilter.class)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/actuator/health").permitAll()
                        .anyRequest().denyAll())
                // Preserve the existing denial status for anonymous protected requests.
                .exceptionHandling(errors -> errors.authenticationEntryPoint(
                        (request, response, exception) -> response.sendError(403)))
                .oauth2ResourceServer(resource -> resource.authenticationManagerResolver(request -> authenticationManager))
                .build();
    }
}
