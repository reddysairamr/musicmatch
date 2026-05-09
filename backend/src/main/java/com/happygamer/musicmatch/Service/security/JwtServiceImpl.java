package com.happygamer.musicmatch.Service.security;

import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServiceImpl implements JwtService {
    @Value("${jwtSecret}")
    private String jwtSecret ;

    @Value("${jwtExpirationMs}")
    private long jwtExpirationMs ;

    @Override
    public String generateJwt(String userId) {
        return Jwts.builder()
            .id(UUID.randomUUID().toString())
            .subject(userId)
            .issuedAt(new Date())
            .expiration(new Date((new Date()).getTime() + jwtExpirationMs))
            .signWith(getSigningKey()) 
            .compact();      
    }

    private SecretKey getSigningKey() {
        byte[] bytesSecret = Decoders.BASE64.decode(jwtSecret) ;
        return Keys.hmacShaKeyFor(bytesSecret) ;
    }

    @Override
    public boolean validateJwt(String jwt) {
        Claims claims = parseJwtAndGetAllClaims(jwt) ;
        Date expirationTime = claims.getExpiration() ;

        if ((new Date()).getTime() < expirationTime.getTime()) {
            return true ;
        }
        return false;  
    }

    @Override
    public Claims parseJwtAndGetAllClaims(String jwt) {  
        return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(jwt).getPayload() ;
    }

    @Override
    public String extractUserId(String jwt) {
        Claims claims = parseJwtAndGetAllClaims(jwt) ;
        return claims.getSubject() ;
    }
    
}
