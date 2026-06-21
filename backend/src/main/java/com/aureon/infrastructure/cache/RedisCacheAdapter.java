package com.aureon.infrastructure.cache;

import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.port.out.PriceCachePort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;

/**
 * Redis-backed implementation of {@link PriceCachePort}. Live prices use a short
 * TTL (65 s) so a missed poll surfaces as a cache miss; chart and indicator
 * payloads use caller-supplied TTLs keyed per range.
 */
@Component
public class RedisCacheAdapter implements PriceCachePort {

    private static final Logger log = LoggerFactory.getLogger(RedisCacheAdapter.class);
    private static final Duration LIVE_TTL = Duration.ofSeconds(65);
    private static final String LIVE_KEY = "price:live:";

    private final StringRedisTemplate redis;
    private final ObjectMapper objectMapper;

    public RedisCacheAdapter(StringRedisTemplate redis, ObjectMapper objectMapper) {
        this.redis = redis;
        this.objectMapper = objectMapper;
    }

    @Override
    public Optional<GoldPrice> getLivePrice(String symbol) {
        String json = redis.opsForValue().get(LIVE_KEY + symbol);
        if (json == null) {
            return Optional.empty();
        }
        try {
            return Optional.of(objectMapper.readValue(json, GoldPrice.class));
        } catch (JsonProcessingException e) {
            log.warn("Failed to deserialize cached live price for {}", symbol, e);
            return Optional.empty();
        }
    }

    @Override
    public void setLivePrice(GoldPrice price) {
        try {
            String json = objectMapper.writeValueAsString(price);
            redis.opsForValue().set(LIVE_KEY + price.symbol(), json, LIVE_TTL);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize live price for {}", price.symbol(), e);
        }
    }

    @Override
    public Optional<String> getChart(String cacheKey) {
        return Optional.ofNullable(redis.opsForValue().get(cacheKey));
    }

    @Override
    public void setChart(String cacheKey, String json, long ttlSeconds) {
        redis.opsForValue().set(cacheKey, json, Duration.ofSeconds(ttlSeconds));
    }

    @Override
    public Optional<String> getIndicator(String cacheKey) {
        return Optional.ofNullable(redis.opsForValue().get(cacheKey));
    }

    @Override
    public void setIndicator(String cacheKey, String json, long ttlSeconds) {
        redis.opsForValue().set(cacheKey, json, Duration.ofSeconds(ttlSeconds));
    }
}
