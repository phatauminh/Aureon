package com.aureon.domain.port.out;

import com.aureon.domain.model.GoldPrice;

import java.util.Optional;

public interface PriceCachePort {

    Optional<GoldPrice> getLivePrice(String symbol);

    void setLivePrice(GoldPrice price);

    Optional<String> getChart(String cacheKey);

    void setChart(String cacheKey, String json, long ttlSeconds);

    Optional<String> getIndicator(String cacheKey);

    void setIndicator(String cacheKey, String json, long ttlSeconds);
}
