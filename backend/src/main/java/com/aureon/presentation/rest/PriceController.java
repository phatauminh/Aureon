package com.aureon.presentation.rest;

import com.aureon.domain.port.in.GetLivePriceUseCase;
import com.aureon.presentation.rest.dto.GoldPriceResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/prices")
public class PriceController {

    private final GetLivePriceUseCase getLivePrice;

    public PriceController(GetLivePriceUseCase getLivePrice) {
        this.getLivePrice = getLivePrice;
    }

    @GetMapping("/live")
    public GoldPriceResponse getLivePrice(
            @RequestParam(name = "symbol", defaultValue = "XAU/USD") String symbol) {
        return GoldPriceResponse.from(getLivePrice.getLivePrice(symbol));
    }
}
