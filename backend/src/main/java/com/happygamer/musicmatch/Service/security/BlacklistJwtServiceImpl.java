package com.happygamer.musicmatch.Service.security;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.happygamer.musicmatch.Repository.BlacklistedJwtRepository;

@Service
public class BlacklistJwtServiceImpl implements BlacklistJwtService{
    @Autowired
    private BlacklistedJwtRepository blacklistedJwtRepository ;

    @Override
    public boolean checkBlacklist(String jti) {
        return blacklistedJwtRepository.existsById(jti) ;
    }

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.DAYS) 
    private void cleanUpBlackListedJwts(){
        blacklistedJwtRepository.deleteExpiredBlacklistJwt((new Date()).getTime()) ;
    }
    
}
