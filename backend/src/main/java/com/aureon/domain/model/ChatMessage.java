package com.aureon.domain.model;

import java.time.Instant;

public record ChatMessage(
        Role role,
        String content,
        Instant timestamp,
        boolean dataGrounded
) {
    public enum Role {
        USER,
        ASSISTANT
    }
}
