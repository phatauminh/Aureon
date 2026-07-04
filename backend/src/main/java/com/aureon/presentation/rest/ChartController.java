package com.aureon.presentation.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aureon.domain.model.ChartRange;
import com.aureon.domain.port.in.GetPriceHistoryUseCase;
import com.aureon.presentation.rest.dto.OhlcvResponse;

@RestController
@RequestMapping("/api/v1/charts")
public class ChartController {

    private final GetPriceHistoryUseCase getPriceHistory;

    public ChartController(GetPriceHistoryUseCase getPriceHistory) {
        this.getPriceHistory = getPriceHistory;
    }

    @GetMapping("/history")
    public OhlcvResponse getPriceHistory(
            @RequestParam(name = "symbol", defaultValue = "XAU/USD") String symbol,
            @RequestParam(name = "range") String range) {
        ChartRange chartRange = ChartRange.fromCode(range);
        return OhlcvResponse.from(getPriceHistory.getHistory(symbol, chartRange));
    }
}
