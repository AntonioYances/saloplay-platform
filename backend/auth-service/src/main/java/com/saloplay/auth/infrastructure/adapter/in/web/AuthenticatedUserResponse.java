package com.saloplay.auth.infrastructure.adapter.in.web;

import java.util.UUID;

public record AuthenticatedUserResponse(

        UUID id,

        String username,

        String email,

        String role

) {

}