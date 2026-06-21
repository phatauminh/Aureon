package com.aureon.infrastructure.scheduler;

import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.port.out.GoldPriceRepository;
import com.aureon.domain.port.out.PriceCachePort;
import com.aureon.domain.port.out.PriceFeedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Polls the upstream price feed for each configured symbol on a fixed delay and
 * writes the result to both the cache and the time-series store. A failure for
 * one symbol is logged and swallowed so the scheduler keeps running.
 */
@Component
public class PricePollingScheduler {

    private static final Logger log = LoggerFactory.getLogger(PricePollingScheduler.class);

    private final PriceFeedPort priceFeed;
    private final PriceCachePort cache;
    private final GoldPriceRepository repository;
    private final List<String> symbols;

    public PricePollingScheduler(
            PriceFeedPort priceFeed,
            PriceCachePort cache,
            GoldPriceRepository repository,
            @Value("${aureon.symbols}") List<String> symbols) {
        this.priceFeed = priceFeed;
        this.cache = cache;
        this.repository = repository;
        this.symbols = symbols;
    }

    @Scheduled(
            fixedDelayString = "${aureon.pricefeed.poll-interval-ms:55000}",
            initialDelayString = "${aureon.pricefeed.initial-delay-ms:2000}")
    public void pollPrices() {
        for (String symbol : symbols) {
            try {
                GoldPrice price = priceFeed.fetchLive(symbol);
                cache.setLivePrice(price);
                repository.save(price);
                log.debug("Polled {} = {} {}", symbol, price.price(), price.currency());
            } catch (Exception e) {
                log.warn("Price poll failed for {}: {}", symbol, e.getMessage());
            }
        }
    }
}
