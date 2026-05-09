package com.happygamer.musicmatch.Service.generic;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Pojo.ExchangeCodeForAccessToken;

public interface SpotifyService {
    MusicPreference createMusicPreferenceByExchangeCodeForAccessToken(String userId, ExchangeCodeForAccessToken exchangeCodeForAccessToken) ;
}
