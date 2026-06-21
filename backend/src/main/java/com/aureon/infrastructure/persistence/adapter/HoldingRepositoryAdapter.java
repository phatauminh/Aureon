package com.aureon.infrastructure.persistence.adapter;

import com.aureon.domain.model.Holding;
import com.aureon.domain.port.out.HoldingRepository;
import com.aureon.infrastructure.persistence.entity.HoldingEntity;
import com.aureon.infrastructure.persistence.mapper.HoldingMapper;
import com.aureon.infrastructure.persistence.repository.HoldingJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class HoldingRepositoryAdapter implements HoldingRepository {

    private final HoldingJpaRepository jpa;
    private final HoldingMapper mapper;

    public HoldingRepositoryAdapter(HoldingJpaRepository jpa, HoldingMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public List<Holding> findByUserId(UUID userId) {
        return jpa.findByUserId(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Holding> findByIdAndUserId(UUID id, UUID userId) {
        return jpa.findByIdAndUserId(id, userId).map(mapper::toDomain);
    }

    @Override
    public Holding save(Holding holding) {
        HoldingEntity entity = mapper.toEntity(holding);
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        return mapper.toDomain(jpa.save(entity));
    }

    @Override
    @Transactional
    public void deleteByIdAndUserId(UUID id, UUID userId) {
        jpa.deleteByIdAndUserId(id, userId);
    }
}
