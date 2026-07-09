package com.saloplay.auth.application.usecase;

import com.saloplay.auth.application.dto.LoginCommand;
import com.saloplay.auth.domain.exception.InvalidCredentialsException;
import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.in.LoginUseCase;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import com.saloplay.auth.domain.port.out.TokenGeneratorPort;
import com.saloplay.auth.infrastructure.adapter.in.web.AuthenticatedUserResponse;
import com.saloplay.auth.infrastructure.adapter.in.web.LoginResponse;
import com.saloplay.auth.infrastructure.adapter.in.web.mapper.AuthWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginInteractor implements LoginUseCase {

    private final AuthUserRepositoryPort authUserRepositoryPort;
    private final PasswordEncoder passwordEncoder;
    private final TokenGeneratorPort tokenGeneratorPort;
    private final AuthWebMapper authWebMapper;

    @Override
    public LoginResponse login(LoginCommand command) {
        AuthUser user = authUserRepositoryPort.findByEmail(command.email())
                .orElseThrow(InvalidCredentialsException::new);
        if (!passwordEncoder.matches(command.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }
        String accessToken = tokenGeneratorPort.generateAccessToken(user);
        return new LoginResponse(
                accessToken,
                "Bearer",
                tokenGeneratorPort.getAccessTokenExpirationSeconds(),
                authWebMapper.toAuthenticatedUserResponse(user)
        );
    }
}
