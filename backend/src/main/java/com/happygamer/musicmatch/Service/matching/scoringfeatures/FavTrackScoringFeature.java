package com.happygamer.musicmatch.Service.matching.scoringfeatures;

import java.util.List;

import org.springframework.stereotype.Component;

import com.happygamer.musicmatch.Entity.FavTrack;
import com.happygamer.musicmatch.Entity.MusicPreference;

@Component
public class FavTrackScoringFeature implements ScoringFeature{

    @Override
    public double calculate(MusicPreference userAMusicPreference, MusicPreference userBMusicPreference) {
        //TODO: optimize this method to handle scale later
        //finds similarty in artist spotify ID among the two lists
        List<FavTrack> userAFavTracks = userAMusicPreference.getFavTracks() ;
        List<FavTrack> userBFavTracks = userBMusicPreference.getFavTracks() ;

        //a defensive check in case for any reason userAFavTracks or userBFavTracks are null
        if (userAFavTracks == null || userBFavTracks == null){
            return 0 ;
        }
        
        int sameCount = 0 ;
        int totalCount = 0 ;
        for (int i = 0 ; i < userAFavTracks.size() ; i ++){
            for (int j = 0 ; j < userBFavTracks.size() ; j ++){
                if (userAFavTracks.get(i).getSpotifyTrackId().equals(userBFavTracks.get(j).getSpotifyTrackId())){
                    sameCount += 1 ;
                }
            }
        }    
        totalCount = userAFavTracks.size() + (userBFavTracks.size() - sameCount) ;
        double jaccardSimilarity = (double)sameCount/totalCount;    
        return jaccardSimilarity ;
    }
    
}
