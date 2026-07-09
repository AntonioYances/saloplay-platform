package com.saloplay.auth.infrastructure.adapter.in.web;

import com.saloplay.auth.application.dto.LoginCommand;
import com.saloplay.auth.application.dto.RegisterUserCommand;
import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.in.LoginUseCase;
import com.saloplay.auth.domain.port.in.RegisterUserUseCase;
import com.saloplay.auth.infrastructure.security.AuthenticatedUserPrincipal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUseCase loginUseCase;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthUserResponse register(@Valid @RequestBody RegisterUserRequest request) {
        RegisterUserCommand command = new RegisterUserCommand(
                request.username(),
                request.email(),
                request.password()
        );
        AuthUser user = registerUserUseCase.register(command);
        return new AuthUserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.isActive(),
                user.getCreatedAt()
        );
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request
    ) {
        LoginCommand command = new LoginCommand(
                request.email(),
                request.password()
        );
        return loginUseCase.login(command);
    }

    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    public AuthenticatedUserResponse me() {Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        AuthenticatedUserPrincipal principal = (AuthenticatedUserPrincipal) authentication.getPrincipal();

        return new AuthenticatedUserResponse(

                UUID.fromString(principal.id()),

                principal.username(),

                principal.email(),

                principal.role()

        );

    }
}
