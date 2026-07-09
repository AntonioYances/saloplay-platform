package com.saloplay.auth.domain.exception;

import org.springframework.http.HttpStatus;

public class EmailAlreadyExistsException extends BusinessException {

    public EmailAlreadyExistsException(String email) {

        super(
                "El correo ya está registrado: " + email,
                AuthErrorCode.EMAIL_ALREADY_EXISTS.getCode(),
                HttpStatus.CONFLICT
        );
    }
}
