package com.saloplay.auth.domain.port.out;

public interface TokenValidatorPort {

    boolean isTokenValid(String token);

    String getUserIdFromToken(String token);

    String getEmailFromToken(String token);

    String getRoleFromToken(String token);

    String getUsernameFromToken(String token);

}
