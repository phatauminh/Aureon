package com.aureon.infrastructure.persistence.repository;

import com.aureon.infrastructure.persistence.entity.GoldPriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface GoldPriceJpaRepository extends JpaRepository<GoldPriceEntity, Long> {

    Optional<GoldPriceEntity> findFirstBySymbolOrderByRecordedAtDesc(String symbol);

    List<GoldPriceEntity> findBySymbolAndRecordedAtBetweenOrderByRecordedAtAsc(
            String symbol, Instant from, Instant to);

    Optional<GoldPriceEntity> findFirstBySymbolAndRecordedAtLessThanEqualOrderByRecordedAtDesc(
            String symbol, Instant before);
}
