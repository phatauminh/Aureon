package com.aureon.domain.model;

import java.util.List;

/**
 * Historical OHLCV series for a symbol over a requested range.
 *
 * @param dataComplete {@code false} when stored history starts after the
 *                     requested range began (i.e. the platform has not yet
 *                     accumulated data covering the full window)
 */
public record PriceHistory(
        String symbol,
        String range,
        List<OhlcvCandle> candles,
        boolean dataComplete
) {
}
