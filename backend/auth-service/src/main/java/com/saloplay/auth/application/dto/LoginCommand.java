package com.saloplay.auth.application.dto;

public record LoginCommand(

        String email,

        String password

) {

}
