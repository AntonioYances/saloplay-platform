package com.saloplay.auth.unit;
import com.saloplay.auth.application.dto.LoginCommand;
import com.saloplay.auth.application.usecase.LoginInteractor;
import com.saloplay.auth.domain.exception.InvalidCredentialsException;
import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import com.saloplay.auth.domain.port.out.TokenGeneratorPort;
import com.saloplay.auth.infrastructure.adapter.in.web.LoginResponse;
import com.saloplay.auth.infrastructure.adapter.in.web.mapper.AuthWebMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class LoginInteractorTest {

    @Mock
    private AuthUserRepositoryPort authUserRepositoryPort;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private TokenGeneratorPort tokenGeneratorPort;

    @Mock
    private AuthWebMapper authWebMapper;

    @InjectMocks
    private LoginInteractor loginInteractor;

    @Test
    void shouldLoginSuccessfully() {
        LoginCommand command = new LoginCommand("antonio@test.com", "123456");
        AuthUser user = AuthUser.builder()
                .id(UUID.randomUUID())
                .username("antonio")
                .email("antonio@test.com")
                .password("encoded-password")
                .role("USER")
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();
        when(authUserRepositoryPort.findByEmail(command.email()))
                .thenReturn(Optional.of(user));
        when(passwordEncoder.matches(command.password(), user.getPassword()))
                .thenReturn(true);
        when(tokenGeneratorPort.generateAccessToken(user))
                .thenReturn("fake-jwt-token");
        when(tokenGeneratorPort.getAccessTokenExpirationSeconds())
                .thenReturn(3600L);
        LoginResponse response = loginInteractor.login(command);
        assertEquals("fake-jwt-token", response.accessToken());
        assertEquals("Bearer", response.tokenType());
        assertEquals(3600L, response.expiresIn());
        verify(authUserRepositoryPort).findByEmail(command.email());
        verify(passwordEncoder).matches(command.password(), user.getPassword());
        verify(tokenGeneratorPort).generateAccessToken(user);
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {
        LoginCommand command = new LoginCommand("noexiste@test.com", "123456");
        when(authUserRepositoryPort.findByEmail(command.email()))
                .thenReturn(Optional.empty());
        assertThrows(
                InvalidCredentialsException.class,
                () -> loginInteractor.login(command)
        );
        verify(authUserRepositoryPort).findByEmail(command.email());
        verify(passwordEncoder, never()).matches(anyString(), anyString());
        verify(tokenGeneratorPort, never()).generateAccessToken(any());
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsInvalid() {
        LoginCommand command = new LoginCommand("antonio@test.com", "wrong");
        AuthUser user = AuthUser.builder()
                .id(UUID.randomUUID())
                .username("antonio")
                .email("antonio@test.com")
                .password("encoded-password")
                .role("USER")
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();
        when(authUserRepositoryPort.findByEmail(command.email()))
                .thenReturn(Optional.of(user));
        when(passwordEncoder.matches(command.password(), user.getPassword()))
                .thenReturn(false);
        assertThrows(
                InvalidCredentialsException.class,
                () -> loginInteractor.login(command)
        );
        verify(authUserRepositoryPort).findByEmail(command.email());
        verify(passwordEncoder).matches(command.password(), user.getPassword());
        verify(tokenGeneratorPort, never()).generateAccessToken(any());
    }
}
