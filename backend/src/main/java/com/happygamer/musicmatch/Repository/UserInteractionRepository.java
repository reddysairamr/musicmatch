package com.happygamer.musicmatch.Repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;

import com.happygamer.musicmatch.Entity.UserInteraction;
import com.happygamer.musicmatch.Entity.composite.UserInteractionId;
import com.happygamer.musicmatch.Entity.User;

@Repository
public interface UserInteractionRepository extends CrudRepository<UserInteraction, UserInteractionId> {
    // Check existence of a record for a performer‑receiver pair
    boolean existsByActionPerformerUserIdAndActionReceiverUserId(User performer, User receiver);

    // Retrieve the existing interaction for a pair
    java.util.Optional<UserInteraction> findByActionPerformerUserIdAndActionReceiverUserId(User performer, User receiver);
}
