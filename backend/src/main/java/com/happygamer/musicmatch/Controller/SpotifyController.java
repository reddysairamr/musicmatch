package com.happygamer.musicmatch.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Pojo.ExchangeCodeForAccessToken;
import com.happygamer.musicmatch.Service.generic.SpotifyService;

import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins = "*") //TODO : Make sure to rethink about which cross origins you want to allow to hit your controller
public class SpotifyController {
    @Autowired
    private SpotifyService spotifyService ;

    @PostMapping("/users/user/{userId}/spotify/connect")
    public ResponseEntity<MusicPreference> connectSpotifyToCreateMusicPreference (@PathVariable String userId, @RequestBody ExchangeCodeForAccessToken exchangeCodeForAccessToken) {
        String authCode = exchangeCodeForAccessToken.getAuthorizationCode() ;

        if (authCode == null || authCode.isEmpty()){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }
        MusicPreference musicPreference = spotifyService.createMusicPreferenceByExchangeCodeForAccessToken(userId, exchangeCodeForAccessToken) ;
        return new ResponseEntity<>(musicPreference, HttpStatus.CREATED) ;
        
    }

}