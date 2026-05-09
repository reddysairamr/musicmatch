package com.happygamer.musicmatch.Service.generic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.happygamer.musicmatch.Entity.BlackListedJwt;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Exception.UserNotFoundException;
import com.happygamer.musicmatch.Pojo.JWTResponse;
import com.happygamer.musicmatch.Pojo.UserRegistrationData;
import com.happygamer.musicmatch.Repository.BlacklistedJwtRepository;
import com.happygamer.musicmatch.Repository.UserRepository;
import com.happygamer.musicmatch.Service.security.JwtService;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository ;

    @Autowired 
    private PasswordEncoder passwordEncoder ;

    @Autowired
    private JwtService jwtService ;

    @Autowired
    private BlacklistedJwtRepository blacklistedJwtRepository ;

    @Override
    public User getUserById(String id)   {
        Optional<User> userOpt = userRepository.findById(id) ;
            
        if (userOpt.isPresent()){
            User user = userOpt.get() ;
            return user ;
        }
        throw new UserNotFoundException(id) ;          
    }

    @Override
    public void deleteUserById(String id)   {
        userRepository.deleteById(id);
    }

    @Override
    public User saveUser(UserRegistrationData userRegData) {
        User user = new User() ;
        user.setFirstName(userRegData.getFirstName());
        user.setLastName(userRegData.getLastName());
        user.setMobileNumber(userRegData.getMobileNumber());
        user.setCountry(userRegData.getCountry());
        user.setCity(userRegData.getCity());
        user.setStreetAddress(userRegData.getStreetAddress());
        user.setState(userRegData.getState());
        user.setUserBio(userRegData.getUserBio());
        user.setUsername(userRegData.getUsername());
        user.setDateOfBirth(userRegData.getDateOfBirth());
        user.setHashedPassword(passwordEncoder.encode(userRegData.getPassword()));
   
        return userRepository.save(user) ;
    }

    @Override
    public User updateUserById(String id, User newUser) {
        Optional<User> userOptional = userRepository.findById(id) ;
        if (userOptional.isPresent()){
            User existingUser = userOptional.get() ;
            existingUser.setFirstName(newUser.getFirstName());
            existingUser.setLastName(newUser.getLastName());
            existingUser.setMobileNumber(newUser.getMobileNumber());
            existingUser.setCity(newUser.getCity());
            existingUser.setState(newUser.getState());
            existingUser.setCountry(newUser.getCountry());
            existingUser.setStreetAddress(newUser.getStreetAddress());
            existingUser.setDateOfBirth(newUser.getDateOfBirth());
            existingUser.setMusicPreference(newUser.getMusicPreference());
            return userRepository.save(existingUser);
        }
        throw new UserNotFoundException(id) ;
    }
    
    @Override
    public List<User> getUsers() {
        Iterable<User> userIterable = userRepository.findAll() ;
        List<User> userList = new ArrayList<>() ;
        userIterable.forEach(userList :: add);
        return userList ;
    }

    @Override
    public JWTResponse loginUser(String username, String password) {
        Optional<User> userOptional = userRepository.findByUsername(username) ;
        if (userOptional.isPresent()) {
            String hashedPassword = userOptional.get().getHashedPassword() ;
            boolean isPasswordCorrect = passwordEncoder.matches(password, hashedPassword) ;           
            
            if (isPasswordCorrect) {
                String jwt = jwtService.generateJwt(userOptional.get().getId()) ;
                JWTResponse newJwt = new JWTResponse() ;
                newJwt.setJwt(jwt);
                return newJwt ;
            }
            return null ;
        }
        throw new UserNotFoundException(username) ;

    }

    @Override
    public boolean logoutUser(HttpServletRequest request) {
        String token = request.getHeader("Authorization") ;
        if (token != null && token.startsWith("Bearer ")) {
            String jwt = token.substring(7) ;
            Claims claims = jwtService.parseJwtAndGetAllClaims(jwt) ;
            String jti = claims.getId() ;
            long expiresAt = claims.getExpiration().getTime() ;
            BlackListedJwt blackListedJwt = new BlackListedJwt(jti, expiresAt) ;
    
            BlackListedJwt blacklisted = blacklistedJwtRepository.save(blackListedJwt) ;
            
            if (blacklisted != null) return true ;

        }
        return false ;
    }
}
