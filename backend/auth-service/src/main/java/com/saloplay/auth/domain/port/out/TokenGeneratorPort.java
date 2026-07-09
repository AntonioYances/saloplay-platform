package com.saloplay.auth.domain.port.out;

import com.saloplay.auth.domain.model.AuthUser;

public interface TokenGeneratorPort {

    String generateAccessToken(AuthUser user);

    Long getAccessTokenExpirationSeconds();
}
