package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.User;
import com.aureon.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    User toDomain(UserEntity entity);

    @Mapping(target = "updatedAt", ignore = true)
    UserEntity toEntity(User domain);
}
