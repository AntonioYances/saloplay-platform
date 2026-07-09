package com.saloplay.auth.infrastructure.security;

import java.util.UUID;

public record AuthenticatedUserPrincipal(
        String id,
        String username,
        String email,
        String role
) {
}
