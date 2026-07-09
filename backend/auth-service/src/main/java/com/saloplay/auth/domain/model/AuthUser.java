package com.saloplay.auth.domain.model;

import lombok.Builder;
import lombok.Getter;


import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Builder
public class AuthUser {

    private UUID id;

    private String username;

    private String email;

    private String password;

    private String role;

    private boolean active;

    private LocalDateTime createdAt;

}
