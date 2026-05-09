package com.happygamer.musicmatch.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.happygamer.musicmatch.Entity.Match;
import com.happygamer.musicmatch.Entity.User;

@Repository
public interface MatchRepository extends CrudRepository<Match, String> {

    @Query("SELECT m FROM Match m WHERE m.userA = :user OR m.userB = :user ORDER BY m.totalMatchScore DESC")
    List<Match> findAllMatchesForUser(@Param("user") User user, Pageable pageable) ;

    @Query("SELECT m FROM Match m WHERE (m.userA = :userA AND m.userB = :userB) OR (m.userA = :userB AND m.userB = :userA)")
    Optional<Match> findMatchByUserPair(@Param("userA") User userA, @Param("userB") User userB);
}
