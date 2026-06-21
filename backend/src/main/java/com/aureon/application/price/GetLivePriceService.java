package com.aureon.application.price;

import com.aureon.domain.exception.PriceFeedUnavailableException;
import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.model.LivePriceSnapshot;
import com.aureon.domain.port.in.GetLivePriceUseCase;
import com.aureon.domain.port.out.GoldPriceRepository;
import com.aureon.domain.port.out.PriceCachePort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

/**
 * Resolves the latest price for a symbol, preferring the cache and falling back
 * to the persisted time-series (flagged {@code stale}). Computes the change
 * versus the closing price from roughly 24 hours earlier.
 */
@Service
public class GetLivePriceService implements GetLivePriceUseCase {

    private static final Duration LOOKBACK = Duration.ofHours(24);

    private final PriceCachePort cache;
    private final GoldPriceRepository repository;

    public GetLivePriceService(PriceCachePort cache, GoldPriceRepository repository) {
        this.cache = cache;
        this.repository = repository;
    }

    @Override
    public LivePriceSnapshot getLivePrice(String symbol) {
        boolean stale = false;
        Optional<GoldPrice> cached = cache.getLivePrice(symbol);
        GoldPrice current = cached.orElse(null);

        if (current == null) {
            current = repository.findLatestBySymbol(symbol)
                    .orElseThrow(() -> new PriceFeedUnavailableException(
                            "No price data available for " + symbol));
            stale = true;
        }

        BigDecimal changeAmount = BigDecimal.ZERO;
        BigDecimal changePercent = BigDecimal.ZERO;

        if (current.changeAmount() != null && current.changePercent() != null) {
            // Prefer the change reported directly by the feed (GoldAPI ch / chp).
            changeAmount = current.changeAmount();
            changePercent = current.changePercent();
        } else {
            // Fall back to computing the change versus the close from ~24 h earlier.
            Instant lookbackPoint = current.recordedAt().minus(LOOKBACK);
            Optional<GoldPrice> previous = repository.findLatestBySymbolBefore(symbol, lookbackPoint);
            if (previous.isPresent()) {
                BigDecimal prevPrice = previous.get().price();
                if (prevPrice.signum() != 0) {
                    changeAmount = current.price().subtract(prevPrice);
                    changePercent = changeAmount
                            .divide(prevPrice, 8, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100))
                            .setScale(4, RoundingMode.HALF_UP);
                }
            }
        }

        return new LivePriceSnapshot(
                current.symbol(),
                current.price(),
                current.currency(),
                current.source(),
                current.recordedAt(),
                changeAmount,
                changePercent,
                stale);
    }
}
