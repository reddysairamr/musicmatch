package com.happygamer.musicmatch.Pojo;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationData {
    @NotBlank(message = "Username cannot be blank and must be unique")
    private String username ;

    @NotBlank(message = "Password cannot be left blank")
    private String password ;

    @NotBlank(message = "First name cannot be left blank ")
    private String firstName ;

    @NotBlank(message = "Last name cannot be left blank ")
    private String lastName ;

    @NotBlank(message = "Mobile number cannot be left blank ")
    private String mobileNumber ;

    @NotBlank(message = "City cannot be left blank ")
    private String city ;

    @NotBlank(message = "State cannot be left blank ")
    private String state ;

    @NotBlank(message = "Country cannot be left blank ")
    private String country ;

    @NotBlank(message = "Street Address cannot be left blank ")
    private String streetAddress ;

    //TODO: Later if you want to create an age based restriction for the user in your app, think of adding more validation rules here for DoB
    @DateTimeFormat(pattern = "YYYY-MM-DD")
    private LocalDate dateOfBirth ;

    
    private String userBio ;
}
