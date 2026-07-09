package com.saloplay.auth.application.dto;

public record RegisterUserCommand(

        String username,

        String email,

        String password

) {

}
