package com.happygamer.musicmatch.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Service.generic.MusicPreferenceService;


@RestController
public class MusicPreferenceController {

    @Autowired
    private MusicPreferenceService musicPreferenceService ;

    @GetMapping("/musicpreferences/all")
    public ResponseEntity<List<MusicPreference>> getAllMusicPreferences(){
        return new ResponseEntity<>(musicPreferenceService.getMusicPreferences(), HttpStatus.OK) ;
    }

    // @PutMapping("/users/{userId}/musicpreference")
    // public ResponseEntity<MusicPreference> updateMusicPreferenceByUserId(@PathVariable String userId, @Valid @RequestBody MusicPreference musicPreference){
    //     return new ResponseEntity<>(musicPreferenceService.updateMusicPreferenceById(userId, musicPreference), HttpStatus.CREATED) ;
    // }

    
    
    
}
