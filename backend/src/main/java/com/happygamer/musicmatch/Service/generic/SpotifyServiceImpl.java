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
        User user = userService.getUserById(userId);
        AccessTokenResponse accessTokenResponse = exchangeCodeForAccessTokenResponse(exchangeCodeForAccessToken);

        MusicPreference musicPreference = new MusicPreference();

        // Populate favourite artists and tracks using dedicated helper methods for clarity
        List<SpotifyUserTopArtist> topArtists = fetchSpotifyUsertopArtists(accessTokenResponse);
        musicPreference.setFavArtists(mapArtists(topArtists, musicPreference));

        List<SpotifyUserTopTrack> topTracks = fetchSpotifyUsertopTracks(accessTokenResponse);
        musicPreference.setFavTracks(mapTracks(topTracks, musicPreference));

        musicPreference.setUser(user);
        musicPreferenceService.saveMusicPreference(userId, musicPreference);
        return musicPreference;
    }

    /**
     * Convert a list of Spotify artist DTOs into {@link FavArtist} entities linked to the given {@link MusicPreference}.
     */
    private List<FavArtist> mapArtists(List<SpotifyUserTopArtist> spotifyArtists, MusicPreference musicPreference) {
        List<FavArtist> favArtists = new ArrayList<>();
        for (SpotifyUserTopArtist artist : spotifyArtists) {
            FavArtist favArtist = new FavArtist();
            favArtist.setSpotifyArtistId(artist.getSpotifyArtistId());
            favArtist.setArtistName(artist.getArtistName());
            // Additional fields such as genres or popularity can be set here when needed.
            favArtist.setMusicPreference(musicPreference);
            favArtists.add(favArtist);
        }
        return favArtists;
    }

    /**
     * Convert a list of Spotify track DTOs into {@link FavTrack} entities linked to the given {@link MusicPreference}.
     */
    private List<FavTrack> mapTracks(List<SpotifyUserTopTrack> spotifyTracks, MusicPreference musicPreference) {
        List<FavTrack> favTracks = new ArrayList<>();
        for (SpotifyUserTopTrack track : spotifyTracks) {
            FavTrack favTrack = new FavTrack();
            favTrack.setSpotifyTrackId(track.getSpotifyTrackId());
            favTrack.setTrackName(track.getTrackName());
            // Additional fields such as popularity can be set here when needed.
            favTrack.setMusicPreference(musicPreference);
            favTracks.add(favTrack);
        }
        return favTracks;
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
