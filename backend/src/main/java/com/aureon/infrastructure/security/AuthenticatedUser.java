package com.aureon.infrastructure.security;

import java.util.UUID;

/**
 * Authenticated principal placed in the Spring Security context after a JWT is
 * validated. Carries the persisted user id and email.
 */
public record AuthenticatedUser(UUID userId, String email) {
}
