package com.fraud.api.security;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Constants and helpers for extracting an RFC 6750 bearer token from the Authorization header.
 * Kept in one place so the "Bearer " prefix and header name are not duplicated across filters
 * and controllers.
 */
public final class BearerTokens {

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";

    private BearerTokens() {}

    /** Returns the raw token from an Authorization: Bearer &lt;token&gt; header, or {@code null}. */
    public static String extract(HttpServletRequest request) {
        return extract(request.getHeader(AUTHORIZATION_HEADER));
    }

    /** Returns the raw token from an Authorization header value, or {@code null}. */
    public static String extract(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith(BEARER_PREFIX)) {
            return null;
        }
        return authorizationHeader.substring(BEARER_PREFIX.length());
    }
}
