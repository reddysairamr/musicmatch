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
@Table(name = "Favorite_Artists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FavArtist {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String favArtistId ;

    @Column(name = "spotify_track_id", nullable = false)
    private String spotifyArtistId ;

    @Column(name = "artist_name")
    private String artistName ;

    @JsonIgnore
    @ManyToOne(optional = false)
    @JoinColumn(name = "music_preference_id", referencedColumnName = "id", nullable = false)
    private MusicPreference musicPreference ;
}
