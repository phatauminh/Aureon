package com.aureon.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PriceAlert(
        UUID id,
        UUID userId,
        String symbol,
        BigDecimal thresholdPrice,
        String currency,
        AlertDirection direction,
        AlertStatus status,
        Instant createdAt,
        Instant triggeredAt,
        BigDecimal triggerPrice
) {
}
