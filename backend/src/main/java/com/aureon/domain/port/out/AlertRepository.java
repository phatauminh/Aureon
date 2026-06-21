package com.aureon.domain.port.out;

import com.aureon.domain.model.PriceAlert;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AlertRepository {

    List<PriceAlert> findByUserId(UUID userId);

    List<PriceAlert> findActiveBySymbol(String symbol);

    PriceAlert save(PriceAlert alert);

    Optional<PriceAlert> findByIdAndUserId(UUID id, UUID userId);

    PriceAlert update(PriceAlert alert);
}
