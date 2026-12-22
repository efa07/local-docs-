package com.saas.employeefinance.security;

import java.time.Instant;
import java.util.Collection;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;

public final class ActiveTenantClaims implements OAuth2TokenValidator<Jwt> {
    private final ActiveTenantProperties properties;

    public ActiveTenantClaims(ActiveTenantProperties properties) {
        this.properties = properties;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {
        Object tenant = jwt.getClaims().get("tenant_id");
        Object roles = jwt.getClaims().get("efs_roles");
        Object issuer = jwt.getClaims().get("iss");
        Object subject = jwt.getClaims().get("sub");
        boolean valid = issuer instanceof String name && ActorIdentity.validIssuer(name)
                && name.equals(properties.issuer())
                && subject instanceof String text && ActorIdentity.validSubject(text)
                && tenant instanceof String id && TenantSecurityContext.validTenant(id)
                && validAudience(jwt.getClaims().get("aud"))
                && jwt.getExpiresAt() != null && jwt.getIssuedAt() != null
                && jwt.getIssuedAt().isBefore(jwt.getExpiresAt())
                && !jwt.getIssuedAt().isAfter(Instant.now())
                && roles instanceof Collection<?> collection
                && collection.stream().allMatch(role -> role instanceof String roleName
                    && TenantSecurityContext.validRole(roleName) && properties.recognizedRoles().contains(roleName));
        return valid ? OAuth2TokenValidatorResult.success()
                : OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token", "Invalid active-tenant contract", null));
    }

    private boolean validAudience(Object value) {
        return properties.audience().equals(value)
                || value instanceof Collection<?> audiences
                    && audiences.stream().allMatch(audience -> audience instanceof String text && !text.isBlank())
                    && audiences.contains(properties.audience());
    }
}
