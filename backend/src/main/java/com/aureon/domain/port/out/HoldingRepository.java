package com.aureon.domain.port.out;

import com.aureon.domain.model.Holding;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HoldingRepository {

    List<Holding> findByUserId(UUID userId);

    Optional<Holding> findByIdAndUserId(UUID id, UUID userId);

    Holding save(Holding holding);

    void deleteByIdAndUserId(UUID id, UUID userId);
}
