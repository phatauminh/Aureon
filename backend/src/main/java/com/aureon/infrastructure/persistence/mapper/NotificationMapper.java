package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.Notification;
import com.aureon.infrastructure.persistence.entity.NotificationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NotificationMapper {

    Notification toDomain(NotificationEntity entity);

    NotificationEntity toEntity(Notification domain);
}
