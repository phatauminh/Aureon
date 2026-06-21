package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.WatchlistItem;
import com.aureon.infrastructure.persistence.entity.WatchlistItemEntity;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-21T13:33:43+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class WatchlistMapperImpl implements WatchlistMapper {

    @Override
    public WatchlistItem toDomain(WatchlistItemEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        UUID userId = null;
        String symbol = null;
        String label = null;
        Instant createdAt = null;

        id = entity.getId();
        userId = entity.getUserId();
        symbol = entity.getSymbol();
        label = entity.getLabel();
        createdAt = entity.getCreatedAt();

        WatchlistItem watchlistItem = new WatchlistItem( id, userId, symbol, label, createdAt );

        return watchlistItem;
    }

    @Override
    public WatchlistItemEntity toEntity(WatchlistItem domain) {
        if ( domain == null ) {
            return null;
        }

        WatchlistItemEntity watchlistItemEntity = new WatchlistItemEntity();

        watchlistItemEntity.setId( domain.id() );
        watchlistItemEntity.setUserId( domain.userId() );
        watchlistItemEntity.setSymbol( domain.symbol() );
        watchlistItemEntity.setLabel( domain.label() );
        watchlistItemEntity.setCreatedAt( domain.createdAt() );

        return watchlistItemEntity;
    }
}
