package com.saloplay.auth.infrastructure.adapter.out.security;

import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.domain.port.out.TokenGeneratorPort;
import com.saloplay.auth.infrastructure.config.JwtProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtTokenGeneratorAdapter implements TokenGeneratorPort {

    private final JwtProperties jwtProperties;

    @Override
    public String generateAccessToken(AuthUser user) {
        Date now = new Date();
        Date expiration = new Date(
                now.getTime() + jwtProperties.getExpiration() * 1000
        );
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("username", user.getUsername())
                .claim("role", user.getRole())
                .issuedAt(now)
                .expiration(expiration)
                .signWith(getSigningKey())
                .compact();
    }

    @Override
    public Long getAccessTokenExpirationSeconds() {
        return jwtProperties.getExpiration();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8)
        );
    }
}
