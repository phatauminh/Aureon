package com.aureon.infrastructure.persistence.adapter;

import com.aureon.domain.model.AlertStatus;
import com.aureon.domain.model.PriceAlert;
import com.aureon.domain.port.out.AlertRepository;
import com.aureon.infrastructure.persistence.entity.PriceAlertEntity;
import com.aureon.infrastructure.persistence.mapper.AlertMapper;
import com.aureon.infrastructure.persistence.repository.AlertJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AlertRepositoryAdapter implements AlertRepository {

    private final AlertJpaRepository jpa;
    private final AlertMapper mapper;

    public AlertRepositoryAdapter(AlertJpaRepository jpa, AlertMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public List<PriceAlert> findByUserId(UUID userId) {
        return jpa.findByUserId(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<PriceAlert> findActiveBySymbol(String symbol) {
        return jpa.findBySymbolAndStatus(symbol, AlertStatus.ACTIVE).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public PriceAlert save(PriceAlert alert) {
        PriceAlertEntity entity = mapper.toEntity(alert);
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        return mapper.toDomain(jpa.save(entity));
    }

    @Override
    public Optional<PriceAlert> findByIdAndUserId(UUID id, UUID userId) {
        return jpa.findByIdAndUserId(id, userId).map(mapper::toDomain);
    }

    @Override
    public PriceAlert update(PriceAlert alert) {
        return mapper.toDomain(jpa.save(mapper.toEntity(alert)));
    }
}
