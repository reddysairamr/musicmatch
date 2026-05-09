package com.happygamer.musicmatch.Repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.happygamer.musicmatch.Entity.BlackListedJwt;

import jakarta.transaction.Transactional;

@Repository
public interface BlacklistedJwtRepository extends CrudRepository<BlackListedJwt, String> {

    @Modifying
    @Transactional
    @Query("DELETE FROM BlackListedJwt WHERE expiresAt < :now")
    void deleteExpiredBlacklistJwt(long now);
    
}
