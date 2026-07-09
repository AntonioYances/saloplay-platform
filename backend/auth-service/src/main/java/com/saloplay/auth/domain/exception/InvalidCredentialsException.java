package com.saloplay.auth.domain.exception;

import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends BusinessException {

    public InvalidCredentialsException() {

        super(
                "Credenciales inválidas",
                AuthErrorCode.INVALID_CREDENTIALS.getCode(),
                HttpStatus.UNAUTHORIZED
        );
    }
}
