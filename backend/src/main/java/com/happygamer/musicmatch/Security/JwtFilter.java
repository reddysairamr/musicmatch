package com.happygamer.musicmatch.Security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.happygamer.musicmatch.Service.security.BlacklistJwtService;
import com.happygamer.musicmatch.Service.security.JwtService;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
    @Autowired
    private JwtService jwtService ;

    @Autowired
    private BlacklistJwtService blacklistJwtService ;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String jwt = parseJwt(request) ;

        if (jwt != null) {
            boolean isJwtBlacklisted = checkBlacklistedOrNot(jwt) ;
            if (isJwtBlacklisted){
                filterChain.doFilter(request, response) ;
                return ;
            }

            if (jwtService.validateJwt(jwt)) {
                String tokenUserId = jwtService.extractUserId(jwt) ;
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(tokenUserId, null, Collections.emptyList()) ;
                SecurityContextHolder.getContext().setAuthentication(authenticationToken) ;
            }
            
        }
        filterChain.doFilter(request, response) ;
    }

    private boolean checkBlacklistedOrNot(String jwt) {
        Claims claims = jwtService.parseJwtAndGetAllClaims(jwt) ;
        String jti = claims.getId() ;  
        
        return blacklistJwtService.checkBlacklist(jti) ;
    }

    private String parseJwt(HttpServletRequest request) {
        String token = request.getHeader("Authorization") ;
        if (token != null && token.startsWith("Bearer ")) return token.substring(7) ;
        return null ;
    } 
       
}
