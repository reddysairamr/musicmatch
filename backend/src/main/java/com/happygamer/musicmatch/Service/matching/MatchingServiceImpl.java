package com.happygamer.musicmatch.Service.matching;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.happygamer.musicmatch.Entity.Match;
import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Exception.MusicPreferenceNotFoundException;
import com.happygamer.musicmatch.Exception.UserNotFoundException;
import com.happygamer.musicmatch.Pojo.UserRecommendation;
import com.happygamer.musicmatch.Repository.MatchRepository;
import com.happygamer.musicmatch.Repository.UserRepository;
import com.happygamer.musicmatch.Service.matching.scoringfeatures.ScoringFeature;

import jakarta.transaction.Transactional;

@Service
public class MatchingServiceImpl implements MatchingService{

    @Value("${waitTimeMs}")
    private long waitTimeMs ;

    @Autowired
    private MatchRepository matchRepository ;
    
    @Autowired
    private UserRepository userRepository ;

    @Autowired
    private List<ScoringFeature> features ;

    @Override
    public double getTotalMatchScore(User userA, User userB) {
        MusicPreference userAMusicPreference = userA.getMusicPreference() ;
        MusicPreference userBMusicPreference = userB.getMusicPreference() ;

        if (userAMusicPreference == null){
            throw new MusicPreferenceNotFoundException(userA.getId()) ;
        }
        if (userBMusicPreference == null){
            throw new MusicPreferenceNotFoundException(userB.getId()) ;
        }

        double totalMatchScore = 0 ;
        for (ScoringFeature feature : features){
            totalMatchScore += feature.calculate(userAMusicPreference, userBMusicPreference) ;
        }
        return totalMatchScore/features.size() ;
    }

    @Override
    public List<UserRecommendation> getUserRecommendations(String userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new UserNotFoundException(userId);
        }

        // TODO: think of what will happen if matchesHavingUser returns 1 million items from your DB
        // Get the top 20 results (Page 0, Size 20)
        Pageable topTwenty = PageRequest.of(0, 20);
        Instant expiryThreshold = Instant.now().minusMillis(waitTimeMs) ;
        List<Match> matches = matchRepository.findAllMatchesForUserExcludingPassed(userOpt.get(), expiryThreshold, topTwenty);

        List<UserRecommendation> recommendedUsers = new ArrayList<>();
        for (Match match : matches) {
            User otherUser = null;
            if (match.getUserA().getId().equals(userId)) {
                otherUser = match.getUserB();
            } else if (match.getUserB().getId().equals(userId)) {
                otherUser = match.getUserA();
            }
            if (otherUser != null) {
                recommendedUsers.add(mapUserToRecommendation(otherUser));
            }
        }
        return recommendedUsers;
    }

    /**
     * Helper method to convert a {@link User} entity into a {@link UserRecommendation} DTO.
     * This centralises the field‑mapping logic and removes duplication from the recommendation
     * generation code.
     */
    private UserRecommendation mapUserToRecommendation(User user) {
        UserRecommendation userRec = new UserRecommendation();
        userRec.setUserId(user.getId());
        userRec.setFirstName(user.getFirstName());
        userRec.setLastName(user.getLastName());
        // userRec.setMobileNumber(user.getMobileNumber());
        userRec.setUserBio(user.getUserBio());
        userRec.setCity(user.getCity());
        userRec.setCountry(user.getCountry());
        userRec.setDateOfBirth(user.getDateOfBirth());
        // userRec.setStreetAddress(user.getStreetAddress());
        userRec.setState(user.getState());
        return userRec;
    }

    //TODO: All saves are part of one giant transaction that commits at the very end. What do you think happens if an exception is thrown halfway through processing 1000 user pairs?
    @Transactional
    @Scheduled(fixedRate = 60, timeUnit = TimeUnit.SECONDS)
    public void computeMatchScores() {
        //TODO: Here you are loading all the users in the database, this could be a huge bottleneck, later think of any other alternatives to this 
        Iterable<User> usersIterable = userRepository.findAll() ;
        List<User> users = new ArrayList<>() ;
        usersIterable.forEach(users::add) ;

        for (int i = 0 ; i < users.size() ; i ++){
            for (int j = i + 1 ; j < users.size() ; j ++){
                //skip all the users who don't have a music preference set up yet 
                if (users.get(i).getMusicPreference() == null || users.get(j).getMusicPreference() == null) {
                    continue ;
                }

                //TODO : do care to check out this part of the code as this is where we are actually computing matches and persisting them to DB every 6 hrs

                double totalMatchScore = getTotalMatchScore(users.get(i), users.get(j)) ;

                Optional<Match> matchOpt = matchRepository.findMatchByUserPair(users.get(i), users.get(j)) ;
                if (matchOpt.isPresent()){
                    matchOpt.get().setTotalMatchScore(totalMatchScore);
                    matchRepository.save(matchOpt.get()) ;
                }
                else {
                    Match match = new Match() ;
                    match.setUserA(users.get(i));
                    match.setUserB(users.get(j));
                    match.setTotalMatchScore(totalMatchScore);
                    matchRepository.save(match) ;
                } 
            }
        }
        
    }
}
