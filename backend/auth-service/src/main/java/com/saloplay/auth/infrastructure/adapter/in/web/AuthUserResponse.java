package com.saloplay.auth.infrastructure.adapter.in.web;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuthUserResponse(

        UUID id,
        String username,

        String email,

        String role,

        boolean active,
        LocalDateTime createdAt

) {

}