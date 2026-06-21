package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.Holding;
import com.aureon.infrastructure.persistence.entity.HoldingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HoldingMapper {

    Holding toDomain(HoldingEntity entity);

    @Mapping(target = "updatedAt", ignore = true)
    HoldingEntity toEntity(Holding domain);
}
