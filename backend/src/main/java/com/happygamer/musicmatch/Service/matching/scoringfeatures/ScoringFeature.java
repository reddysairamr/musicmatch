package com.happygamer.musicmatch.Service.matching.scoringfeatures;

import com.happygamer.musicmatch.Entity.MusicPreference;

public interface ScoringFeature {
    double calculate(MusicPreference userAMusicPreference, MusicPreference userBMusicPreference) ;
}
