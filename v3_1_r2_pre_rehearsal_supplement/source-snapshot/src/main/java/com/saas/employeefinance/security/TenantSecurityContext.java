package com.saas.employeefinance.security;

import java.security.Principal;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.oauth2.jwt.JwtDecoder;

/** Pass explicitly from the authenticated application boundary to domain services. */
public record TenantSecurityContext(String tenantId, ActorIdentity identity, Set<String> roles) implements Principal {
    private static final Pattern TENANT = Pattern.compile("[A-Za-z0-9][A-Za-z0-9._-]{0,127}");
    private static final Pattern ROLE = Pattern.compile("EFS_[A-Z0-9_]+");

    public TenantSecurityContext {
        if (!validTenant(tenantId) || identity == null || roles == null
                || !roles.stream().allMatch(TenantSecurityContext::validRole)) {
            throw new IllegalArgumentException("Invalid tenant context");
        }
        roles = Set.copyOf(roles);
    }

    public TenantSecurityContext(String tenantId, String subject, String issuer, Set<String> roles) {
        this(tenantId, new ActorIdentity(issuer, subject), roles);
    }

    public String actorId() {
        return identity.subject();
    }

    public String issuer() {
        return identity.issuer();
    }

    @Override
    public String getName() {
        return actorId();
    }

    @Override
    public String toString() {
        return "TenantSecurityContext[redacted]";
    }

    static boolean validTenant(String value) {
        return value != null && TENANT.matcher(value).matches();
    }

    static boolean validRole(String value) {
        return value != null && ROLE.matcher(value).matches();
    }

    /** Security wiring only. The configured decoder must verify the bearer token before conversion. */
    public static AuthenticationManager bearerAuthenticationManager(JwtDecoder decoder) {
        var provider = new JwtAuthenticationProvider(decoder);
        provider.setJwtAuthenticationConverter(jwt -> authenticated(new TenantSecurityContext(
                (String) jwt.getClaims().get("tenant_id"), (String) jwt.getClaims().get("sub"),
                (String) jwt.getClaims().get("iss"), Set.copyOf(jwt.getClaimAsStringList("efs_roles")))));
        return provider::authenticate;
    }

    static AbstractAuthenticationToken authenticated(TenantSecurityContext context) {
        return new VerifiedAuthentication(context);
    }

    public static Optional<TenantSecurityContext> verified(Authentication authentication) {
        return authentication instanceof VerifiedAuthentication verified && verified.isAuthenticated()
                ? Optional.of(verified.getPrincipal()) : Optional.empty();
    }

    public static TenantSecurityContext from(Authentication authentication) {
        return verified(authentication).orElseThrow(() -> new AccessDeniedException("Trusted tenant context required"));
    }

    public void requireRole(String role) {
        if (role == null || !roles.contains(role)) {
            throw new AccessDeniedException("Required authority missing");
        }
    }

    private static final class VerifiedAuthentication extends AbstractAuthenticationToken {
        private final TenantSecurityContext principal;

        private VerifiedAuthentication(TenantSecurityContext principal) {
            super(principal.roles().stream().map(SimpleGrantedAuthority::new).toList());
            this.principal = principal;
            super.setAuthenticated(true);
        }

        @Override
        public void setAuthenticated(boolean authenticated) {
            if (authenticated) {
                throw new IllegalArgumentException("Cannot elevate an existing authentication");
            }
            super.setAuthenticated(false);
        }

        @Override
        public TenantSecurityContext getPrincipal() {
            return principal;
        }

        @Override
        public Object getCredentials() {
            return null;
        }
    }
}
