package com.aureon.infrastructure.persistence.adapter;

import com.aureon.domain.model.WatchlistItem;
import com.aureon.domain.port.out.WatchlistRepository;
import com.aureon.infrastructure.persistence.entity.WatchlistItemEntity;
import com.aureon.infrastructure.persistence.mapper.WatchlistMapper;
import com.aureon.infrastructure.persistence.repository.WatchlistJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public class WatchlistRepositoryAdapter implements WatchlistRepository {

    private final WatchlistJpaRepository jpa;
    private final WatchlistMapper mapper;

    public WatchlistRepositoryAdapter(WatchlistJpaRepository jpa, WatchlistMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public List<WatchlistItem> findByUserId(UUID userId) {
        return jpa.findByUserId(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public WatchlistItem save(WatchlistItem item) {
        WatchlistItemEntity entity = mapper.toEntity(item);
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        return mapper.toDomain(jpa.save(entity));
    }

    @Override
    @Transactional
    public void deleteByUserIdAndSymbol(UUID userId, String symbol) {
        jpa.deleteByUserIdAndSymbol(userId, symbol);
    }

    @Override
    public boolean existsByUserIdAndSymbol(UUID userId, String symbol) {
        return jpa.existsByUserIdAndSymbol(userId, symbol);
    }
}
