package com.aureon.domain.port.out;

import com.aureon.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    Optional<User> findByGoogleSub(String googleSub);

    Optional<User> findById(UUID id);

    User upsert(User user);
}
