package com.saloplay.auth.infrastructure.adapter.out.persistence;

import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import com.saloplay.auth.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.saloplay.auth.infrastructure.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.saloplay.auth.infrastructure.adapter.out.persistence.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class AuthUserRepositoryAdapter implements AuthUserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    private final UserPersistenceMapper mapper;

    @Override
    public AuthUser save(AuthUser user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = userJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<AuthUser> findByEmail(String email) {

        return userJpaRepository
                .findByEmail(email)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<AuthUser> findById(UUID id) {

        return userJpaRepository
                .findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

}
