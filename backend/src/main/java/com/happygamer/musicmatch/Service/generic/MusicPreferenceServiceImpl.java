package com.happygamer.musicmatch.Service.generic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Exception.MusicPreferenceNotFoundException;
import com.happygamer.musicmatch.Exception.UserNotFoundException;
import com.happygamer.musicmatch.Repository.MusicPreferenceRepository;
import com.happygamer.musicmatch.Repository.UserRepository;

@Service
public class MusicPreferenceServiceImpl implements MusicPreferenceService {
    @Autowired
    private MusicPreferenceRepository musicPreferenceRepository ;

    @Autowired
    private UserRepository userRepository ;

    @Override
    public MusicPreference getMusicPreferenceByUserId(String userId)   {
        Optional<User> userOpt = userRepository.findById(userId) ;
        if (userOpt.isPresent()){
            User user = userOpt.get() ;
            MusicPreference musicPref = user.getMusicPreference() ;
            if (musicPref == null) throw new MusicPreferenceNotFoundException(userId) ;
            return musicPref ;
        }
        throw new UserNotFoundException(userId) ;
    }

    @Override
    public void deleteMusicPreferenceById(String userId)   {
        Optional<User> userOpt = userRepository.findById(userId) ;
        if (userOpt.isPresent()){
            User user = userOpt.get() ;
            user.setMusicPreference(null);
            userRepository.save(user) ;
        }
        else {
            throw new UserNotFoundException(userId);
        }
    }

    @Override
    public User saveMusicPreference(String userId, MusicPreference musicPreference) {
        Optional<User> userOpt = userRepository.findById(userId) ;
        if (userOpt.isPresent()){
            User user = userOpt.get() ;
            user.setMusicPreference(musicPreference);
            return userRepository.save(user) ;
        }
        throw new UserNotFoundException(userId) ;
    }

    // @Override
    // public MusicPreference updateMusicPreferenceById(String userId, MusicPreference newMusicPreference){
    //     Optional<User> userOpt = userRepository.findById(userId) ;
    //     if (userOpt.isPresent()){
    //         User user = userOpt.get() ;
    //         MusicPreference existingMusicPreference = user.getMusicPreference() ; 
    //         if (existingMusicPreference == null){
    //             throw new MusicPreferenceNotFoundException(userId) ;
    //         }
    //         existingMusicPreference.setFavGenre(newMusicPreference.getFavGenre());
    //         return userRepository.save(user).getMusicPreference()  ; 
    //     }
    //     throw new UserNotFoundException(userId) ;
    // }
    
    @Override
    public List<MusicPreference> getMusicPreferences() {
        Iterable<MusicPreference> musicPrefIterable = musicPreferenceRepository.findAll() ;
        List<MusicPreference> musicPrefList = new ArrayList<>() ;
        musicPrefIterable.forEach(musicPrefList :: add);
        return musicPrefList ;
    }

}
