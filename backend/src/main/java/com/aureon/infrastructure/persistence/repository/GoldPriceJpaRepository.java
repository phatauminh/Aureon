package com.aureon.infrastructure.persistence.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aureon.infrastructure.persistence.entity.GoldPriceEntity;

public interface GoldPriceJpaRepository extends JpaRepository<GoldPriceEntity, Long> {

    Optional<GoldPriceEntity> findFirstBySymbolOrderByRecordedAtDesc(String symbol);

    Optional<GoldPriceEntity> findFirstBySymbolOrderByRecordedAtAsc(String symbol);

    List<GoldPriceEntity> findBySymbolAndRecordedAtBetweenOrderByRecordedAtAsc(
            String symbol, Instant from, Instant to);

    Optional<GoldPriceEntity> findFirstBySymbolAndRecordedAtLessThanEqualOrderByRecordedAtDesc(
            String symbol, Instant before);
}
