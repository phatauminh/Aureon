package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.User;
import com.aureon.infrastructure.persistence.entity.UserEntity;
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
public class UserMapperImpl implements UserMapper {

    @Override
    public User toDomain(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        String googleSub = null;
        String email = null;
        String displayName = null;
        String avatarUrl = null;
        Instant createdAt = null;

        id = entity.getId();
        googleSub = entity.getGoogleSub();
        email = entity.getEmail();
        displayName = entity.getDisplayName();
        avatarUrl = entity.getAvatarUrl();
        createdAt = entity.getCreatedAt();

        User user = new User( id, googleSub, email, displayName, avatarUrl, createdAt );

        return user;
    }

    @Override
    public UserEntity toEntity(User domain) {
        if ( domain == null ) {
            return null;
        }

        UserEntity userEntity = new UserEntity();

        userEntity.setId( domain.id() );
        userEntity.setGoogleSub( domain.googleSub() );
        userEntity.setEmail( domain.email() );
        userEntity.setDisplayName( domain.displayName() );
        userEntity.setAvatarUrl( domain.avatarUrl() );
        userEntity.setCreatedAt( domain.createdAt() );

        return userEntity;
    }
}
