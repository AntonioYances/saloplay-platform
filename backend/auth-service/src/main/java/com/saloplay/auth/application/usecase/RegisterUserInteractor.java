package com.saloplay.auth.application.usecase;

import com.saloplay.auth.application.dto.RegisterUserCommand;
import com.saloplay.auth.domain.exception.EmailAlreadyExistsException;
import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.in.RegisterUserUseCase;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class RegisterUserInteractor implements RegisterUserUseCase {

    private final AuthUserRepositoryPort authUserRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthUser register(RegisterUserCommand command) {

        if (authUserRepositoryPort.existsByEmail(command.email())) {

            throw new EmailAlreadyExistsException(command.email());

        }

        AuthUser user = AuthUser.builder()
                .id(UUID.randomUUID())
                .username(command.username())
                .email(command.email())
                .password(passwordEncoder.encode(command.password()))
                .role("USER")
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();
        return authUserRepositoryPort.save(user);
    }
}
