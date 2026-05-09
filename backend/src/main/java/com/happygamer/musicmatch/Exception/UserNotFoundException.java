package com.happygamer.musicmatch.Exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException (String name){
        super(
            "The user with field name '" + name + "' does not exist in our records." 
        ) ;
    }

}
