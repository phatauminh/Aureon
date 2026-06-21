package com.aureon.infrastructure.persistence.repository;

import com.aureon.domain.model.AlertStatus;
import com.aureon.infrastructure.persistence.entity.PriceAlertEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AlertJpaRepository extends JpaRepository<PriceAlertEntity, UUID> {

    List<PriceAlertEntity> findByUserId(UUID userId);

    List<PriceAlertEntity> findBySymbolAndStatus(String symbol, AlertStatus status);

    Optional<PriceAlertEntity> findByIdAndUserId(UUID id, UUID userId);
}
