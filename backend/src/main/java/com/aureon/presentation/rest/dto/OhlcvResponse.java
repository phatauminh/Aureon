package com.aureon.presentation.rest.dto;

import java.util.List;

import com.aureon.domain.model.PriceHistory;

/**
 * Historical OHLCV API response (per contracts/charts.yaml OhlcvResponse).
 */
public record OhlcvResponse(
        String symbol,
        String range,
        List<OhlcvCandleResponse> candles,
        boolean dataComplete
) {
    public static OhlcvResponse from(PriceHistory history) {
        return new OhlcvResponse(
                history.symbol(),
                history.range(),
                history.candles().stream().map(OhlcvCandleResponse::from).toList(),
                history.dataComplete());
    }
}
