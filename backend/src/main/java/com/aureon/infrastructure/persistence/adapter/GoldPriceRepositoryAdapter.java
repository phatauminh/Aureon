package com.aureon.infrastructure.persistence.adapter;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.port.out.GoldPriceRepository;
import com.aureon.infrastructure.persistence.entity.GoldPriceEntity;
import com.aureon.infrastructure.persistence.mapper.GoldPriceMapper;
import com.aureon.infrastructure.persistence.repository.GoldPriceJpaRepository;

@Repository
public class GoldPriceRepositoryAdapter implements GoldPriceRepository {

    private final GoldPriceJpaRepository jpa;
    private final GoldPriceMapper mapper;

    public GoldPriceRepositoryAdapter(GoldPriceJpaRepository jpa, GoldPriceMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public GoldPrice save(GoldPrice price) {
        GoldPriceEntity saved = jpa.save(mapper.toEntity(price));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<GoldPrice> findLatestBySymbol(String symbol) {
        return jpa.findFirstBySymbolOrderByRecordedAtDesc(symbol).map(mapper::toDomain);
    }

    @Override
    public List<GoldPrice> findBySymbolBetween(String symbol, Instant from, Instant to) {
        return jpa.findBySymbolAndRecordedAtBetweenOrderByRecordedAtAsc(symbol, from, to)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<GoldPrice> findEarliestBySymbol(String symbol) {
        return jpa.findFirstBySymbolOrderByRecordedAtAsc(symbol).map(mapper::toDomain);
    }

    @Override
    public Optional<GoldPrice> findLatestBySymbolBefore(String symbol, Instant before) {
        return jpa.findFirstBySymbolAndRecordedAtLessThanEqualOrderByRecordedAtDesc(symbol, before)
                .map(mapper::toDomain);
    }
}
