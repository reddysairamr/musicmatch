package com.happygamer.musicmatch.Exception;

public class MusicPreferenceNotFoundException extends RuntimeException{
    public MusicPreferenceNotFoundException(String userId){
        super("We could not find a music preference for the user with userID " + userId + ".");
    }
}
