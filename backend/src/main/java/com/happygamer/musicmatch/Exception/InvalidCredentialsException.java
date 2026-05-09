package com.happygamer.musicmatch.Exception;

public class InvalidCredentialsException extends RuntimeException{
    public InvalidCredentialsException(){
        super("Username or password is incorrect");
    }
}
