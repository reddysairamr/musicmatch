package com.happygamer.musicmatch.Exception;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class AppExceptionHandler extends ResponseEntityExceptionHandler {
    
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> handleUserNotFoundException(UserNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(Arrays.asList(ex.getMessage())) ;
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND) ;
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<ObjectError> errors = ex.getBindingResult().getAllErrors() ;
        List<String> defaultErrorMessages = new ArrayList<>() ;
        
        for (ObjectError error : errors){
            defaultErrorMessages.add(error.getDefaultMessage());
        }
        return new ResponseEntity<>(new ErrorResponse(defaultErrorMessages), HttpStatus.BAD_REQUEST) ;
        
    }

    @ExceptionHandler(MusicPreferenceNotFoundException.class)
    public ResponseEntity<Object> handleMusicPreferenceNotFoundException(MusicPreferenceNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(Arrays.asList(ex.getMessage())) ;
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND) ;
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Object> handleInvalidCredentialsException(InvalidCredentialsException ex){
        ErrorResponse errorResponse = new ErrorResponse(Arrays.asList(ex.getMessage())) ;
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED) ;
    }


}
    