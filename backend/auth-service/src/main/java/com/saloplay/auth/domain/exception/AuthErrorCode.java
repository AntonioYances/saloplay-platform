package com.saloplay.auth.domain.exception;

public enum AuthErrorCode {

    EMAIL_ALREADY_EXISTS("AUTH-001"),

    INVALID_CREDENTIALS("AUTH-002"),

    VALIDATION_ERROR("AUTH-400");

    private final String code;

    AuthErrorCode(String code) {

        this.code = code;

    }

    public String getCode() {

        return code;

    }

}