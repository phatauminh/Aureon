package com.aureon.presentation.rest.dto;

import com.aureon.domain.model.LivePriceSnapshot;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Live price API response (per contracts/prices.yaml GoldPriceResponse).
 */
public record GoldPriceResponse(
        String symbol,
        BigDecimal price,
        String currency,
        String source,
        Instant recordedAt,
        BigDecimal changeAmount,
        BigDecimal changePercent,
        boolean stale
) {
    public static GoldPriceResponse from(LivePriceSnapshot snapshot) {
        return new GoldPriceResponse(
                snapshot.symbol(),
                snapshot.price(),
                snapshot.currency(),
                snapshot.source(),
                snapshot.recordedAt(),
                snapshot.changeAmount(),
                snapshot.changePercent(),
                snapshot.stale());
    }
}
