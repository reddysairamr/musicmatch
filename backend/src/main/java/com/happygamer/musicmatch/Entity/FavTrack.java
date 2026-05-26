package com.happygamer.musicmatch.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Favorite_Tracks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FavTrack {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String favTrackId ;

    @Column(name = "spotify_track_id", nullable = false)
    private String spotifyTrackId ;

    // @Column(name = "track_popularity")
    // private Integer trackPopularity ;

    @Column(name = "track_name")
    private String trackName ;

    // @Column(name = "belongs_to_album_name")
    // private String belongsToAlbumName ;

    // @Column(name = "sung_by_artist_name")
    // private String SungByArtistName ;

    @JsonIgnore
    @ManyToOne(optional = false)
    @JoinColumn(name = "music_preference_id", referencedColumnName = "id", nullable = false)
    private MusicPreference musicPreference ;


}
