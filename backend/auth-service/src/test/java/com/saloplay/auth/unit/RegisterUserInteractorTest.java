package com.saloplay.auth.unit;

import com.saloplay.auth.application.dto.RegisterUserCommand;
import com.saloplay.auth.application.usecase.RegisterUserInteractor;
import com.saloplay.auth.domain.exception.EmailAlreadyExistsException;
import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.out.AuthUserRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterUserInteractorTest {

    @Mock
    private AuthUserRepositoryPort authUserRepositoryPort;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private RegisterUserInteractor registerUserService;

    @Test
    void shouldRegisterUserSuccessfully() {

        RegisterUserCommand command = new RegisterUserCommand(
                "antonio",
                "antonio@test.com",
                "123456"
        );
        when(authUserRepositoryPort.existsByEmail(command.email())).thenReturn(false);
        when(authUserRepositoryPort.save(any(AuthUser.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(passwordEncoder.encode(command.password()))
                .thenReturn("encoded-password");
        AuthUser result = registerUserService.register(command);
        assertNotNull(result.getId());
        assertEquals("antonio", result.getUsername());
        assertEquals("antonio@test.com", result.getEmail());
        assertEquals("USER", result.getRole());
        assertEquals("encoded-password", result.getPassword());
        assertTrue(result.isActive());
        verify(authUserRepositoryPort).existsByEmail(command.email());
        verify(authUserRepositoryPort).save(any(AuthUser.class));

    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {

        RegisterUserCommand command = new RegisterUserCommand(
                "antonio",
                "antonio@test.com",
                "123456"
        );
        when(authUserRepositoryPort.existsByEmail(command.email())).thenReturn(true);
        EmailAlreadyExistsException exception = assertThrows(
                EmailAlreadyExistsException.class,
                () -> registerUserService.register(command)
        );
        assertEquals("El correo ya está registrado: antonio@test.com", exception.getMessage());
        verify(authUserRepositoryPort).existsByEmail(command.email());
        verify(authUserRepositoryPort, never()).save(any(AuthUser.class));
    }
}
