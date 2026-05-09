package com.happygamer.musicmatch.Repository;

import org.springframework.data.repository.CrudRepository;

import com.happygamer.musicmatch.Entity.FavArtist;

public interface FavArtistRepository extends CrudRepository<FavArtist, String>{
    
}
