package com.saloplay.auth.infrastructure.config;

import com.saloplay.auth.application.usecase.RegisterUserInteractor;
import com.saloplay.auth.domain.port.in.RegisterUserUseCase;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UseCaseConfig {

    @Bean
    public RegisterUserUseCase registerUserUseCase(
            AuthUserRepositoryPort repository,
            PasswordEncoder passwordEncoder) {
        return new RegisterUserInteractor(
                repository,
                passwordEncoder
        );
    }
}
