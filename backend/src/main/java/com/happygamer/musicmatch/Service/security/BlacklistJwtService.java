package com.happygamer.musicmatch.Service.security;

public interface BlacklistJwtService {
    boolean checkBlacklist(String jti) ;
}
