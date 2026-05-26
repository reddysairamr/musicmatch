package com.happygamer.musicmatch.Pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SpotifyUserTopTrack {

    @JsonProperty("id")
    private String spotifyTrackId ;

    @JsonProperty("name")
    private String trackName ;

    // @JsonProperty("popularity")
    // private Integer trackPopularity ;
}
