package com.happygamer.musicmatch.Service.matching;

import java.util.List;


import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Pojo.UserRecommendation;

public interface MatchingService {

    double getTotalMatchScore(User userA, User userB);

    List<UserRecommendation> getUserRecommendations(String userId);
}
