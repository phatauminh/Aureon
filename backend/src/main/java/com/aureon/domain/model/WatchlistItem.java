package com.aureon.domain.model;

import java.time.Instant;
import java.util.UUID;

public record WatchlistItem(
        UUID id,
        UUID userId,
        String symbol,
        String label,
        Instant createdAt
) {
}
