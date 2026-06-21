package com.aureon.domain.model;

import java.time.Instant;
import java.util.UUID;

public record User(
        UUID id,
        String googleSub,
        String email,
        String displayName,
        String avatarUrl,
        Instant createdAt
) {
}
