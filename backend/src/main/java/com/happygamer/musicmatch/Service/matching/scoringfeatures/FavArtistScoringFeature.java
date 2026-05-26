package com.happygamer.musicmatch.Service.matching.scoringfeatures;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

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
        
        // Build rank maps: artistId -> rank (0-based index)
        Map<String, Integer> rankMapA = new HashMap<>();
        for (int i = 0; i < userAFavArtists.size(); i++) {
            rankMapA.put(userAFavArtists.get(i).getSpotifyArtistId(), i);
        }
        Map<String, Integer> rankMapB = new HashMap<>();
        for (int i = 0; i < userBFavArtists.size(); i++) {
            rankMapB.put(userBFavArtists.get(i).getSpotifyArtistId(), i);
        }

        // Compute raw score based on shared artists
        double rawScore = 0.0;
        int sizeA = userAFavArtists.size();
        int sizeB = userBFavArtists.size();
        for (Map.Entry<String, Integer> entryA : rankMapA.entrySet()) {
            String artistId = entryA.getKey();
            Integer rankA = entryA.getValue();
            Integer rankB = rankMapB.get(artistId);
            if (rankB != null) {
                // weight = n - index (where n is list size)
                double weightA = sizeA - rankA;
                double weightB = sizeB - rankB;
                rawScore += (weightA + weightB) / 2.0; // average weight
            }
        }

        // Compute maximum possible score (perfect rank match for the overlapping portion)
        int overlap = Math.min(sizeA, sizeB);
        double maxScore = 0.0;
        for (int i = 0; i < overlap; i++) {
            double weightA = sizeA - i;
            double weightB = sizeB - i;
            maxScore += (weightA + weightB) / 2.0;
        }

        if (maxScore == 0) {
            return 0.0;
        }
        return rawScore / maxScore;
    }
    
}
