package com.saloplay.auth.infrastructure.adapter.in.web;

public record LoginResponse(

        String accessToken,

        String tokenType,

        Long expiresIn,

        AuthenticatedUserResponse user

) {

}
