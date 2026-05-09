package com.happygamer.musicmatch.Pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
/*
    A POJO class representing Spotify authorization code payload
*/
public class ExchangeCodeForAccessToken {
    private String authorizationCode ;
}
