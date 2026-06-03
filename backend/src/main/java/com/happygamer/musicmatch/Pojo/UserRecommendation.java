package com.happygamer.musicmatch.Pojo;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRecommendation {
    private String userId ;
    private String firstName ;
    private String lastName ;
    // private String mobileNumber ;
    private String city ;
    private String state ;
    private String country ;
    //private String streetAddress ;
    private LocalDate dateOfBirth ;
    private String userBio ;
}
