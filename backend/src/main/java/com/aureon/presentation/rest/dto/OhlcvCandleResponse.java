package com.aureon.presentation.rest.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.aureon.domain.model.OhlcvCandle;

/**
 * A single OHLCV candle (per contracts/charts.yaml OhlcvCandle).
 */
public record OhlcvCandleResponse(
        Instant timestamp,
        BigDecimal open,
        BigDecimal high,
        BigDecimal low,
        BigDecimal close,
        BigDecimal volume
) {
    public static OhlcvCandleResponse from(OhlcvCandle candle) {
        return new OhlcvCandleResponse(
                candle.timestamp(),
                candle.open(),
                candle.high(),
                candle.low(),
                candle.close(),
                candle.volume());
    }
}
