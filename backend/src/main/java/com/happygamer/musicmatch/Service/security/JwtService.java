package com.happygamer.musicmatch.Service.security;

import io.jsonwebtoken.Claims;

public interface JwtService {
    String generateJwt(String userId) ;
    boolean validateJwt(String jwt) ;
    String extractUserId(String jwt) ;
    Claims parseJwtAndGetAllClaims(String jwt) ;
}
