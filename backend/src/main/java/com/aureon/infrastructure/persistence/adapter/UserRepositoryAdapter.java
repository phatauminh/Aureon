package com.aureon.infrastructure.persistence.adapter;

import com.aureon.domain.model.User;
import com.aureon.domain.port.out.UserRepository;
import com.aureon.infrastructure.persistence.entity.UserEntity;
import com.aureon.infrastructure.persistence.mapper.UserMapper;
import com.aureon.infrastructure.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpa;
    private final UserMapper mapper;

    public UserRepositoryAdapter(UserJpaRepository jpa, UserMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Optional<User> findByGoogleSub(String googleSub) {
        return jpa.findByGoogleSub(googleSub).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public User upsert(User user) {
        UserEntity entity = jpa.findByGoogleSub(user.googleSub())
                .orElseGet(UserEntity::new);
        if (entity.getId() == null) {
            entity.setId(user.id() != null ? user.id() : UUID.randomUUID());
        }
        entity.setGoogleSub(user.googleSub());
        entity.setEmail(user.email());
        entity.setDisplayName(user.displayName());
        entity.setAvatarUrl(user.avatarUrl());
        return mapper.toDomain(jpa.save(entity));
    }
}
