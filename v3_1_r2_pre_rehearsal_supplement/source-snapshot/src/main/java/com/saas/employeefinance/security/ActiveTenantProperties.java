package com.saas.employeefinance.security;

import java.util.Set;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("efs.security")
public record ActiveTenantProperties(boolean activeTenantIssuerTrusted, String issuer, String jwksUri,
                                     String audience, Set<String> recognizedRoles, String serverUrl, String realm) {
    @org.springframework.boot.context.properties.bind.ConstructorBinding
    public ActiveTenantProperties {
        realm = realm == null ? "saas-erp" : realm;
        if ((issuer == null || issuer.isBlank()) && secureUri(serverUrl)
                && realm.matches("[A-Za-z0-9._-]+")) {
            issuer = serverUrl.replaceAll("/+$", "") + "/realms/" + realm;
        }
        if ((jwksUri == null || jwksUri.isBlank()) && secureUri(issuer)) {
            jwksUri = issuer.replaceAll("/+$", "") + "/protocol/openid-connect/certs";
        }
        recognizedRoles = recognizedRoles == null ? Set.of() : Set.copyOf(recognizedRoles);
    }

    public ActiveTenantProperties(boolean trusted, String issuer, String jwksUri,
                                  String audience, Set<String> roles) {
        this(trusted, issuer, jwksUri, audience, roles, null, null);
    }

    public boolean configured() {
        return activeTenantIssuerTrusted && ActorIdentity.validIssuer(issuer)
                && !LOCAL_FIXTURE_ISSUER.equals(issuer) && ActorIdentity.secureEndpoint(jwksUri)
                && validAudienceAndRoles();
    }

    /** Reserved for the isolated signed fixture. The normal decoder refuses this exact issuer. */
    public static final String LOCAL_FIXTURE_ISSUER = "https://efs-synthetic.invalid";

    public boolean validAudienceAndRoles() {
        return audience != null && !audience.isBlank() && !recognizedRoles.isEmpty()
                && recognizedRoles.stream().allMatch(TenantSecurityContext::validRole);
    }

    private static boolean secureUri(String value) {
        return ActorIdentity.secureEndpoint(value);
    }
}
