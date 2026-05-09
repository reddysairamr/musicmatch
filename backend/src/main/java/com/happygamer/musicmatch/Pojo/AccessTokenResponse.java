package com.happygamer.musicmatch.Pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
 A POJO class representing 
*/
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccessTokenResponse {
    @JsonProperty("access_token")
    private String accessToken ;

    @JsonProperty("token_type")
    private String tokenType ;

    @JsonProperty("scope")
    private String scope ;

    @JsonProperty("expires_in")
    private int expiresIn ;

    @JsonProperty("refresh_token")
    private String refreshToken ;

}
