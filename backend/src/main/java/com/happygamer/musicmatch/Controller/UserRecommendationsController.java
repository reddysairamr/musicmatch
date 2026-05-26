package com.happygamer.musicmatch.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.happygamer.musicmatch.Pojo.UserRecommendation;
import com.happygamer.musicmatch.Service.matching.MatchingService;

@RestController
@CrossOrigin(origins = "*")
public class UserRecommendationsController {
    @Autowired
    MatchingService matchingService ;
    
    @GetMapping("/users/user/{userId}/recommendations")
    public ResponseEntity<List<UserRecommendation>> getUserRecommendationsForCurrentUser(@PathVariable String userId){
        List<UserRecommendation> recommendedUsers = matchingService.getUserRecommendations(userId) ;
        return new ResponseEntity<>(recommendedUsers, HttpStatus.OK) ;
    }
}
