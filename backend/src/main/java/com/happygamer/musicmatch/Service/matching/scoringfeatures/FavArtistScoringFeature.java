package com.happygamer.musicmatch.Service.matching.scoringfeatures;

import java.util.List;

import org.springframework.stereotype.Component;

import com.happygamer.musicmatch.Entity.FavArtist;
import com.happygamer.musicmatch.Entity.MusicPreference;

@Component
public class FavArtistScoringFeature implements ScoringFeature{

    @Override
    public double calculate(MusicPreference userAMusicPreference, MusicPreference userBMusicPreference) {
        //TODO: optimize this method to handle scale later
        //finds similarty in artist spotify ID among the two lists
        List<FavArtist> userAFavArtists = userAMusicPreference.getFavArtists() ;
        List<FavArtist> userBFavArtists = userBMusicPreference.getFavArtists() ;

        //a defensive check in case for any reason userAFavArtists or userBFavArtists are null
        if (userAFavArtists == null || userBFavArtists == null){
            return 0 ;
        }
        
        int sameCount = 0 ;
        int totalCount = 0 ;
        for (int i = 0 ; i < userAFavArtists.size() ; i ++){
            for (int j = 0 ; j < userBFavArtists.size() ; j ++){
                if (userAFavArtists.get(i).getSpotifyArtistId().equals(userBFavArtists.get(j).getSpotifyArtistId())){
                    sameCount += 1 ;
                }
            }
        }    
        totalCount = userAFavArtists.size() + (userBFavArtists.size() - sameCount) ;
        double jaccardSimilarity = (double)sameCount/totalCount;    
        return jaccardSimilarity ;
    }
    
}
