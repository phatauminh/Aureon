package com.aureon.infrastructure.persistence.repository;

import com.aureon.infrastructure.persistence.entity.HoldingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HoldingJpaRepository extends JpaRepository<HoldingEntity, UUID> {

    List<HoldingEntity> findByUserId(UUID userId);

    Optional<HoldingEntity> findByIdAndUserId(UUID id, UUID userId);

    void deleteByIdAndUserId(UUID id, UUID userId);
}
