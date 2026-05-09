package com.happygamer.musicmatch.Service.generic;

import java.util.List;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;

public interface MusicPreferenceService {
    MusicPreference getMusicPreferenceByUserId(String userId )   ;
    User saveMusicPreference(String userId, MusicPreference musicPreference) ;
    List<MusicPreference> getMusicPreferences();
    // MusicPreference updateMusicPreferenceById(String userId, MusicPreference newMusicPreference) ;
    void deleteMusicPreferenceById(String userId)  ;

}
