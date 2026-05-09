package com.happygamer.musicmatch.Service.generic;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import com.happygamer.musicmatch.Entity.FavArtist;
import com.happygamer.musicmatch.Entity.FavTrack;
import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Pojo.AccessTokenResponse;
import com.happygamer.musicmatch.Pojo.ExchangeCodeForAccessToken;
import com.happygamer.musicmatch.Pojo.SpotifyTopArtistsResponse;
import com.happygamer.musicmatch.Pojo.SpotifyTopTracksResponse;
import com.happygamer.musicmatch.Pojo.SpotifyUserTopArtist;
import com.happygamer.musicmatch.Pojo.SpotifyUserTopTrack;

@Service
public class SpotifyServiceImpl implements SpotifyService {
    @Value("${spotify.client.id}")
    private String clientId;  
    
    @Value("${spotify.client.secret}")
    private String clientSecret;  
    
    @Value("${spotify.redirect.uri}")
    private String redirectUri; 

    @Autowired
    private MusicPreferenceService musicPreferenceService ;

    @Autowired 
    private UserService userService ;

    private WebClient webclientForAccessToken = WebClient.create("https://accounts.spotify.com/api/token") ;

    private WebClient webClientForGeneralUse = WebClient.create("https://api.spotify.com/v1/me/top") ;

    @Override
    public MusicPreference createMusicPreferenceByExchangeCodeForAccessToken(String userId, ExchangeCodeForAccessToken exchangeCodeForAccessToken) {
        User user  = userService.getUserById(userId) ;

        AccessTokenResponse  accessTokenResponse = exchangeCodeForAccessTokenResponse(exchangeCodeForAccessToken) ;

        MusicPreference musicPreference = new MusicPreference() ;

        //TODO: Make each of these forloop things as a separate function to make the code more modular
        List<SpotifyUserTopArtist> spotifyUserTopArtists = fetchSpotifyUsertopArtists(accessTokenResponse) ;
        List<FavArtist> favArtists = new ArrayList<>() ;
        for (int i = 0 ; i < spotifyUserTopArtists.size() ; i ++){    
            FavArtist favArtist = new FavArtist() ;
            favArtist.setSpotifyArtistId(spotifyUserTopArtists.get(i).getSpotifyArtistId());
            favArtist.setArtistName(spotifyUserTopArtists.get(i).getArtistName());
            // System.out.println("GENRE ");
            // System.out.println(String.join(",", spotifyUserTopArtists.get(i).getGenres()));
            // favArtist.setGenres(String.join(",", spotifyUserTopArtists.get(i).getGenres()));
            favArtist.setArtistPopularity(spotifyUserTopArtists.get(i).getArtistPopularity());
            
            favArtist.setMusicPreference(musicPreference); //foreign Key for each favArtist obj
            favArtists.add(favArtist) ;
        }
        musicPreference.setFavArtists(favArtists);

        List<SpotifyUserTopTrack> spotifyUserTopTracks = fetchSpotifyUsertopTracks(accessTokenResponse) ;
        List<FavTrack> favTracks = new ArrayList<>() ;
        for (int i = 0 ; i < spotifyUserTopTracks.size() ; i ++){
            FavTrack favTrack = new FavTrack() ;
            favTrack.setSpotifyTrackId(spotifyUserTopTracks.get(i).getSpotifyTrackId());
            favTrack.setTrackName(spotifyUserTopTracks.get(i).getTrackName());
            favTrack.setTrackPopularity(spotifyUserTopTracks.get(i).getTrackPopularity());

            favTrack.setMusicPreference(musicPreference); //foreign key for each favTrack obj
            favTracks.add(favTrack) ;
        }
        musicPreference.setFavTracks(favTracks);

        musicPreference.setUser(user);
        musicPreferenceService.saveMusicPreference(userId, musicPreference) ;

        return musicPreference ; 
    }

    private List<SpotifyUserTopTrack> fetchSpotifyUsertopTracks(AccessTokenResponse accessTokenResponse) {
        String accessToken = accessTokenResponse.getAccessToken() ;

        List<SpotifyUserTopTrack> topTracks = webClientForGeneralUse.get()
                                    .uri("/tracks?limit=10&offset=0")
                                    .header("Authorization", "Bearer " + accessToken) 
                                    .retrieve()
                                    .bodyToMono(SpotifyTopTracksResponse.class)
                                    .map(SpotifyTopTracksResponse::getItems)
                                    .block() ;
        return topTracks ;
    }

    private List<SpotifyUserTopArtist> fetchSpotifyUsertopArtists(AccessTokenResponse accessTokenResponse) {
        String accessToken = accessTokenResponse.getAccessToken() ;

        List<SpotifyUserTopArtist> topArtists = webClientForGeneralUse.get()
                                    .uri("/artists?limit=10&offset=0")
                                    .header("Authorization", "Bearer " + accessToken) 
                                    .retrieve()
                                    .bodyToMono(SpotifyTopArtistsResponse.class)
                                    .map(SpotifyTopArtistsResponse::getItems)
                                    .block() ;
        return topArtists ;
      
    }

    public AccessTokenResponse exchangeCodeForAccessTokenResponse(ExchangeCodeForAccessToken exchangeCodeForAccessToken) {
        String credentials =  clientId + ":" + clientSecret ;
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
        
        AccessTokenResponse response = webclientForAccessToken.post()
                        .header("Authorization", "Basic " + encodedCredentials)
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)           
                        .body(
                            BodyInserters.fromFormData("grant_type", "authorization_code") 
                                        .with("code", exchangeCodeForAccessToken.getAuthorizationCode())
                                        .with("redirect_uri", redirectUri)
                        )
                        .retrieve()
                        .bodyToMono(AccessTokenResponse.class).block() ;
        return response ;
    }
}
