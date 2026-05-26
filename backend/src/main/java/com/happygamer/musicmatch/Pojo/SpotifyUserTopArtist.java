package com.happygamer.musicmatch.Pojo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SpotifyUserTopArtist {
    @JsonProperty("id")
    private String spotifyArtistId ;

    // @JsonProperty("genres")
    // private List<String> genres ;

    @JsonProperty("name")
    private String artistName ;

    // @JsonProperty("popularity")
    // private Integer artistPopularity ;
    
}
