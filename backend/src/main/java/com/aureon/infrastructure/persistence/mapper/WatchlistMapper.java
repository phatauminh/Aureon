package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.WatchlistItem;
import com.aureon.infrastructure.persistence.entity.WatchlistItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WatchlistMapper {

    WatchlistItem toDomain(WatchlistItemEntity entity);

    WatchlistItemEntity toEntity(WatchlistItem domain);
}
