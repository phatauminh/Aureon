package com.aureon.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * A single open/high/low/close/volume candle over a time bucket.
 *
 * <p>The platform stores point-in-time prices rather than exchange OHLCV, so
 * volume is always zero and open/high/low/close are derived by aggregating the
 * recorded prices that fall within the bucket.
 */
public record OhlcvCandle(
        Instant timestamp,
        BigDecimal open,
        BigDecimal high,
        BigDecimal low,
        BigDecimal close,
        BigDecimal volume
) {
}
