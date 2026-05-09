package com.happygamer.musicmatch.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.happygamer.musicmatch.Entity.MusicPreference;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Pojo.JWTResponse;
import com.happygamer.musicmatch.Pojo.UserLoginRequestData;
import com.happygamer.musicmatch.Pojo.UserRegistrationData;
import com.happygamer.musicmatch.Service.generic.MusicPreferenceService;
import com.happygamer.musicmatch.Service.generic.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "*") //TODO : Make sure to rethink about which cross origins you want to allow to hit your controller
public class UserController {
    @Autowired
    private UserService userService ;

    @Autowired
    private MusicPreferenceService musicPreferenceService ;

    @PostMapping("/user/logout")
    public ResponseEntity<HttpStatus> userLogout(HttpServletRequest httpRequest){
        boolean isLogoutComplete = userService.logoutUser(httpRequest) ;
        if (isLogoutComplete) return new ResponseEntity<>(HttpStatus.OK) ;

        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR) ;
        
    }

    @PostMapping("/user/login")
    public ResponseEntity<Object> userLogin(@RequestBody UserLoginRequestData userLoginRequestData){
        String username = userLoginRequestData.getUsername() ;
        String password = userLoginRequestData.getPassword() ;

        JWTResponse jwt = userService.loginUser(username, password) ;
        if (jwt != null){
            return new ResponseEntity<>(jwt, HttpStatus.OK) ;
        }
        
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED) ;
    }

    @GetMapping("/users/user/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId){
        User user = userService.getUserById(userId) ;
        return new ResponseEntity<>(user, HttpStatus.OK) ;
    }

    @GetMapping("/users/all")
    public ResponseEntity<List<User>> getUsers(){
        return new ResponseEntity<>(userService.getUsers(), HttpStatus.OK) ;
    }

    @PostMapping("/users/user/create")
    public ResponseEntity<User> createUser(@Valid @RequestBody UserRegistrationData userRegData) {
        User createdUser = userService.saveUser(userRegData) ;
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED) ;
    }

    @PutMapping("/users/user/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable String userId, @Valid @RequestBody User user){
        User updatedUser = userService.updateUserById(userId, user) ;
        return new ResponseEntity<>(updatedUser, HttpStatus.CREATED) ;   
    }
        
    @DeleteMapping("/users/user/{userId}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable String userId){    
        userService.deleteUserById(userId) ;
        return new ResponseEntity<>(HttpStatus.OK) ;    
    }

    @GetMapping("/users/user/{userId}/musicPreference")
    public ResponseEntity<MusicPreference> getUserMusicPreference(@PathVariable String userId) {
        MusicPreference musicPref = musicPreferenceService.getMusicPreferenceByUserId(userId) ;
        return new ResponseEntity<>(musicPref, HttpStatus.OK) ;
    }

    @PostMapping("/users/user/{userId}/musicPreference")
    public ResponseEntity<User>saveUserMusicPreference(@PathVariable String userId, @Valid @RequestBody MusicPreference musicPreference){
        return new ResponseEntity<>(musicPreferenceService.saveMusicPreference(userId, musicPreference), HttpStatus.CREATED) ;
    }

    //TODO:  implement PUT endpoint for updating a user's music preference using their ID
    // @PutMapping("/users/user/{id}/musicPreference")
    // public ResponseEntity<User> updateUserMusicPreference(@PathVariable String userId, @RequestBody MusicPreference musicPref){
    //     MusicPreference newMusicPref = musicPreferenceService.
    // }

    @DeleteMapping("/users/user/{userId}/musicPreference")
    public ResponseEntity<HttpStatus> deleteUserMusicPreference(@PathVariable String userId){
        musicPreferenceService.deleteMusicPreferenceById(userId);
        return new ResponseEntity<>(HttpStatus.OK) ;
    }
}
