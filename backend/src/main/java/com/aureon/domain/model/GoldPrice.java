package com.aureon.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Immutable snapshot of a gold price at a point in time.
 *
 * <p>{@code changeAmount} and {@code changePercent} are the change versus the
 * previous close as reported directly by the price feed (GoldAPI {@code ch} /
 * {@code chp}). They are non-null only for live/cached snapshots and are not
 * persisted; when absent the change is computed from stored history instead.
 */
public record GoldPrice(
        String symbol,
        BigDecimal price,
        String currency,
        String source,
        Instant recordedAt,
        BigDecimal changeAmount,
        BigDecimal changePercent
) {
}
