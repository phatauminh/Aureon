package com.aureon.domain.port.out;

import com.aureon.domain.model.GoldPrice;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface GoldPriceRepository {

    GoldPrice save(GoldPrice price);

    Optional<GoldPrice> findLatestBySymbol(String symbol);

    List<GoldPrice> findBySymbolBetween(String symbol, Instant from, Instant to);

    /**
     * Finds the most recent price for a symbol recorded at or before the given instant.
     * Used to compute the 24-hour price change.
     */
    Optional<GoldPrice> findLatestBySymbolBefore(String symbol, Instant before);
}
