package com.happygamer.musicmatch.Repository;

import org.springframework.data.repository.CrudRepository;

import com.happygamer.musicmatch.Entity.MusicPreference;

public interface MusicPreferenceRepository extends CrudRepository<MusicPreference, String> {
    
}
