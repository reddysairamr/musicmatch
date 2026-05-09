package com.happygamer.musicmatch.Service.matching;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.happygamer.musicmatch.Entity.Match;
import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Exception.MusicPreferenceNotFoundException;
import com.happygamer.musicmatch.Exception.UserNotFoundException;
import com.happygamer.musicmatch.Repository.MatchRepository;
import com.happygamer.musicmatch.Repository.UserRepository;
import com.happygamer.musicmatch.Service.matching.scoringfeatures.ScoringFeature;

@Service
public class MatchingServiceImpl implements MatchingService{

    @Autowired
    private MatchRepository matchRepository ;
    
    @Autowired
    private UserRepository userRepository ;

    @Autowired
    private List<ScoringFeature> features ;

    //TODO: For now we are going to treat each feature having equal contribution to total match score calculation
    //later consider what features are really important and what aren't and weigh their contributions accordindly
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
        return totalMatchScore ;
    }

    @Override
    public List<User> getUserRecommendations(String userId) {
        Optional<User> userOpt = userRepository.findById(userId) ;
        if (userOpt.isPresent()){
            List<User> recommendedUsers = new ArrayList<>() ;
            //TODO:think of what will happen if matchesHavingUser returns 1 million items from your DB
            // Get the top 10 results (Page 0, Size 10)
            Pageable topTwenty = PageRequest.of(0, 20);
            List<Match> matches = matchRepository.findAllMatchesForUser(userOpt.get(), topTwenty) ;
            
            for (int i = 0 ; i < matches.size() ; i ++){
                if (matches.get(i).getUserA().getId().equals(userId)){
                    recommendedUsers.add(matches.get(i).getUserB()) ;
                }
                else if (matches.get(i).getUserB().getId().equals(userId)){
                    recommendedUsers.add(matches.get(i).getUserA()) ;
                }
            }
            return recommendedUsers ;
        }
        throw new UserNotFoundException(userId);
    }

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.DAYS)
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
