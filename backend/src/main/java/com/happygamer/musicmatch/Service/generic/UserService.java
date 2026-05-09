package com.happygamer.musicmatch.Service.generic;

import java.util.List;

import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Pojo.JWTResponse;
import com.happygamer.musicmatch.Pojo.UserRegistrationData;

import jakarta.servlet.http.HttpServletRequest;

public interface UserService {
    User getUserById(String id)   ;
    User saveUser(UserRegistrationData userRegData) ;
    List<User> getUsers();
    User updateUserById(String id, User newUser) ;
    void deleteUserById(String id)  ;
    JWTResponse loginUser(String username, String password) ;
    boolean logoutUser(HttpServletRequest request) ;

}
