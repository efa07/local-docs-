package com.saas.employeefinance.security;

import java.net.URI;
import java.net.URISyntaxException;

/** Exact authenticated issuer and subject. Equality preserves both original strings. */
public record ActorIdentity(String issuer, String subject) {
    private static final int MAX_ISSUER_BYTES = 2048;
    private static final int MAX_SUBJECT_SCALARS = 255;

    public ActorIdentity {
        if (!validIssuer(issuer) || !validSubject(subject)) {
            throw new IllegalArgumentException("Invalid actor identity");
        }
    }

    @Override
    public String toString() {
        return "ActorIdentity[redacted]";
    }

    static boolean validIssuer(String value) {
        // The supported issuer URI is ASCII, so the byte and Java length coincide.
        if (value == null || value.isEmpty() || value.length() > MAX_ISSUER_BYTES
                || value.chars().anyMatch(c -> c <= 0x20 || c >= 0x7f)) {
            return false;
        }
        return secureEndpoint(value);
    }

    static boolean secureEndpoint(String value) {
        if (value == null) {
            return false;
        }
        try {
            URI uri = new URI(value).parseServerAuthority();
            return "https".equals(uri.getScheme()) && uri.getHost() != null
                    && uri.getUserInfo() == null && uri.getQuery() == null && uri.getFragment() == null
                    && !uri.getRawAuthority().endsWith(":")
                    && (uri.getPort() == -1 || uri.getPort() > 0 && uri.getPort() <= 65535);
        } catch (URISyntaxException invalid) {
            return false;
        }
    }

    static boolean validSubject(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        var scalars = value.codePoints().iterator();
        int count = 0;
        while (scalars.hasNext()) {
            int scalar = scalars.nextInt();
            if (++count > MAX_SUBJECT_SCALARS
                    || scalar >= Character.MIN_SURROGATE && scalar <= Character.MAX_SURROGATE) {
                return false;
            }
        }
        return true;
    }
}
