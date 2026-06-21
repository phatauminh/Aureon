package com.aureon.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Notification(
        UUID id,
        UUID userId,
        NotificationType type,
        UUID referenceId,
        String title,
        String body,
        boolean read,
        Instant createdAt
) {
}
