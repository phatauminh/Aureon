package com.aureon.application.chart;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.aureon.domain.model.ChartRange;
import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.model.OhlcvCandle;
import com.aureon.domain.model.PriceHistory;
import com.aureon.domain.port.in.GetPriceHistoryUseCase;
import com.aureon.domain.port.out.GoldPriceRepository;

/**
 * Builds an OHLCV history for a symbol by aggregating the stored point-in-time
 * prices into fixed-size time buckets. The platform persists individual price
 * snapshots (not exchange OHLCV), so each candle's open/high/low/close are
 * derived from the prices that fall within its bucket and volume is always zero.
 */
@Service
public class GetPriceHistoryService implements GetPriceHistoryUseCase {

    private final GoldPriceRepository repository;

    public GetPriceHistoryService(GoldPriceRepository repository) {
        this.repository = repository;
    }

    @Override
    public PriceHistory getHistory(String symbol, ChartRange range) {
        Instant now = Instant.now();
        Instant from = now.minus(range.lookback());

        List<GoldPrice> prices = repository.findBySymbolBetween(symbol, from, now);
        List<OhlcvCandle> candles = aggregate(prices, range.bucket().getSeconds());

        boolean dataComplete = repository.findEarliestBySymbol(symbol)
                .map(earliest -> !earliest.recordedAt().isAfter(from))
                .orElse(false);

        return new PriceHistory(symbol, range.code(), candles, dataComplete);
    }

    /**
     * Groups ascending-ordered prices into buckets of {@code bucketSeconds} and
     * reduces each bucket to a single candle.
     */
    private List<OhlcvCandle> aggregate(List<GoldPrice> prices, long bucketSeconds) {
        Map<Long, List<GoldPrice>> buckets = new LinkedHashMap<>();
        for (GoldPrice price : prices) {
            long key = price.recordedAt().getEpochSecond() / bucketSeconds;
            buckets.computeIfAbsent(key, k -> new ArrayList<>()).add(price);
        }

        List<OhlcvCandle> candles = new ArrayList<>(buckets.size());
        for (Map.Entry<Long, List<GoldPrice>> entry : buckets.entrySet()) {
            List<GoldPrice> group = entry.getValue();
            BigDecimal open = group.get(0).price();
            BigDecimal close = group.get(group.size() - 1).price();
            BigDecimal high = open;
            BigDecimal low = open;
            for (GoldPrice price : group) {
                if (price.price().compareTo(high) > 0) {
                    high = price.price();
                }
                if (price.price().compareTo(low) < 0) {
                    low = price.price();
                }
            }
            Instant bucketStart = Instant.ofEpochSecond(entry.getKey() * bucketSeconds);
            candles.add(new OhlcvCandle(bucketStart, open, high, low, close, BigDecimal.ZERO));
        }
        return candles;
    }
}
