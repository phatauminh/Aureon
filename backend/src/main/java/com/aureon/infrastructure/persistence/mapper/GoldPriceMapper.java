package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.GoldPrice;
import com.aureon.infrastructure.persistence.entity.GoldPriceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GoldPriceMapper {

    GoldPrice toDomain(GoldPriceEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "recordedAt", ignore = true)
    GoldPriceEntity toEntity(GoldPrice domain);
}
