package com.happygamer.musicmatch.Service.matching.scoringfeatures;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        
        // Build rank maps: trackId -> rank (0-based index)
        Map<String, Integer> rankMapA = new HashMap<>();
        for (int i = 0; i < userAFavTracks.size(); i++) {
            rankMapA.put(userAFavTracks.get(i).getSpotifyTrackId(), i);
        }
        Map<String, Integer> rankMapB = new HashMap<>();
        for (int i = 0; i < userBFavTracks.size(); i++) {
            rankMapB.put(userBFavTracks.get(i).getSpotifyTrackId(), i);
        }

        // Compute raw score based on shared tracks
        double rawScore = 0.0;
        int sizeA = userAFavTracks.size();
        int sizeB = userBFavTracks.size();
        for (Map.Entry<String, Integer> entryA : rankMapA.entrySet()) {
            String trackId = entryA.getKey();
            Integer rankA = entryA.getValue();
            Integer rankB = rankMapB.get(trackId);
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
