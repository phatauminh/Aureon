package com.aureon.domain.port.out;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import com.aureon.domain.model.GoldPrice;

public interface GoldPriceRepository {

    GoldPrice save(GoldPrice price);

    Optional<GoldPrice> findLatestBySymbol(String symbol);

    List<GoldPrice> findBySymbolBetween(String symbol, Instant from, Instant to);

    /**
     * Finds the oldest stored price for a symbol. Used to determine whether the
     * stored history covers a requested chart range.
     */
    Optional<GoldPrice> findEarliestBySymbol(String symbol);

    /**
     * Finds the most recent price for a symbol recorded at or before the given instant.
     * Used to compute the 24-hour price change.
     */
    Optional<GoldPrice> findLatestBySymbolBefore(String symbol, Instant before);
}
