package com.aureon.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Enriched live-price read model: the latest snapshot plus the 24-hour change
 * and a staleness flag indicating the value came from cache/last-known data
 * because the live feed was unavailable.
 */
public record LivePriceSnapshot(
        String symbol,
        BigDecimal price,
        String currency,
        String source,
        Instant recordedAt,
        BigDecimal changeAmount,
        BigDecimal changePercent,
        boolean stale
) {
}
