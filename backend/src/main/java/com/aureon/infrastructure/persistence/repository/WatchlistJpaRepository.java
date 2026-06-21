package com.aureon.infrastructure.persistence.repository;

import com.aureon.infrastructure.persistence.entity.WatchlistItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WatchlistJpaRepository extends JpaRepository<WatchlistItemEntity, UUID> {

    List<WatchlistItemEntity> findByUserId(UUID userId);

    void deleteByUserIdAndSymbol(UUID userId, String symbol);

    boolean existsByUserIdAndSymbol(UUID userId, String symbol);
}
