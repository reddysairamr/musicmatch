package com.happygamer.musicmatch.Service.matching;

import java.util.List;


import com.happygamer.musicmatch.Entity.User;

public interface MatchingService {

    double getTotalMatchScore(User userA, User userB);

    List<User> getUserRecommendations(String userId);
}
