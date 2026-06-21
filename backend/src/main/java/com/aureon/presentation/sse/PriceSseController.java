package com.aureon.presentation.sse;

import com.aureon.domain.exception.PriceFeedUnavailableException;
import com.aureon.domain.port.in.GetLivePriceUseCase;
import com.aureon.presentation.rest.dto.GoldPriceResponse;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

/**
 * Streams live price snapshots over Server-Sent Events, polling the cache-backed
 * use case every 30 seconds.
 */
@RestController
@RequestMapping("/api/v1/prices")
public class PriceSseController {

    private static final Duration EMIT_INTERVAL = Duration.ofSeconds(30);

    private final GetLivePriceUseCase getLivePrice;

    public PriceSseController(GetLivePriceUseCase getLivePrice) {
        this.getLivePrice = getLivePrice;
    }

    @GetMapping(value = "/live/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<GoldPriceResponse>> streamLivePrices(
            @RequestParam(name = "symbol", defaultValue = "XAU/USD") String symbol) {
        return Flux.interval(Duration.ZERO, EMIT_INTERVAL)
                .map(tick -> {
                    try {
                        GoldPriceResponse payload =
                                GoldPriceResponse.from(getLivePrice.getLivePrice(symbol));
                        return ServerSentEvent.<GoldPriceResponse>builder()
                                .event("price")
                                .data(payload)
                                .build();
                    } catch (PriceFeedUnavailableException e) {
                        return ServerSentEvent.<GoldPriceResponse>builder()
                                .event("unavailable")
                                .comment(e.getMessage())
                                .build();
                    }
                });
    }
}
