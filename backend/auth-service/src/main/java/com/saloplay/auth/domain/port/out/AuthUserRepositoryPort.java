package com.saloplay.auth.domain.port.out;

import com.saloplay.auth.domain.model.AuthUser;

import java.util.Optional;
import java.util.UUID;

public interface AuthUserRepositoryPort {

    AuthUser save(AuthUser user);

    Optional<AuthUser> findByEmail(String email);

    Optional<AuthUser> findById(UUID id);

    boolean existsByEmail(String email);
}
