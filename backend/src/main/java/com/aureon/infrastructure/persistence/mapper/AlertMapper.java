package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.PriceAlert;
import com.aureon.infrastructure.persistence.entity.PriceAlertEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlertMapper {

    PriceAlert toDomain(PriceAlertEntity entity);

    PriceAlertEntity toEntity(PriceAlert domain);
}
