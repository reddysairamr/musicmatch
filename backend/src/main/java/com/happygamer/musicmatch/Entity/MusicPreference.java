package com.happygamer.musicmatch.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "music_preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MusicPreference {
    
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id ;
    
    @JsonIgnore
    @OneToOne(mappedBy = "musicPreference")
    private User user ;
    
    @OrderColumn
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "musicPreference", orphanRemoval = true)
    private List<FavArtist> favArtists ;

    @OrderColumn
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "musicPreference", orphanRemoval = true)
    private List<FavTrack> favTracks ;
}
