package com.happygamer.musicmatch.Pojo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SpotifyTopArtistsResponse {
    @JsonProperty("items")
    private List<SpotifyUserTopArtist> items ;

}
