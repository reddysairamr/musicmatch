package com.happygamer.musicmatch.Repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.happygamer.musicmatch.Entity.User;

public interface UserRepository extends CrudRepository<User, String> {

    Optional<User> findByUsername(String username);

    
}
