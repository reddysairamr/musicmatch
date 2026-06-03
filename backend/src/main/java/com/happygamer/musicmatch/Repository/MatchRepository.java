package com.happygamer.musicmatch.Repository;

import java.time.Instant;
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

    @Query("SELECT m FROM Match m WHERE (m.userA = :userA AND m.userB = :userB) OR (m.userA = :userB AND m.userB = :userA)")
    Optional<Match> findMatchByUserPair(@Param("userA") User userA, @Param("userB") User userB);

    @Query("SELECT m FROM Match m WHERE (m.userA = :user OR m.userB = :user) " +
       "AND NOT EXISTS (SELECT ui FROM UserInteraction ui WHERE ui.action = com.happygamer.musicmatch.Entity.composite.UserAction.PASSED " +
       "AND ui.actionPerformerUserId = :user " +
       "AND ((ui.actionReceiverUserId = m.userA AND m.userB = :user) " +
       "OR (ui.actionReceiverUserId = m.userB AND m.userA = :user)) " +
       "AND  ui.timestamp > :expiryThreshold) " +
       "ORDER BY m.totalMatchScore DESC")
    List<Match> findAllMatchesForUserExcludingPassed(@Param("user") User user, @Param("expiryThreshold") Instant expiryThreshold, Pageable topTwenty);
}
