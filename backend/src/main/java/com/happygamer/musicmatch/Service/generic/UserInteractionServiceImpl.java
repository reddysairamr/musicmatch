package com.happygamer.musicmatch.Service.generic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.happygamer.musicmatch.Entity.UserInteraction;
import com.happygamer.musicmatch.Entity.composite.UserAction;
import com.happygamer.musicmatch.Repository.UserInteractionRepository;
import com.happygamer.musicmatch.Repository.UserRepository;
import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Exception.UserNotFoundException;

import java.time.Instant;
import java.util.Optional;

@Service
public class UserInteractionServiceImpl implements UserInteractionService {

    @Autowired
    private UserInteractionRepository userInteractionRepository ;
    
    @Autowired
    private UserRepository userRepository ;

    /**
     * Stores an action performed by the performer towards the receiver.
     * If a {@link UserInteraction} record already exists for the performer‑receiver pair,
     * the existing record is updated with the new action; otherwise a new record is created.
     */
    @Transactional
    @Override
    public void storeAction(String performerUserId, String receiverUserId, String action) {
        // Retrieve performer and receiver User entities, throwing if not found
        User performer = userRepository.findById(performerUserId)
                .orElseThrow(() -> new UserNotFoundException("performerUserId: " + performerUserId));
        User receiver = userRepository.findById(receiverUserId)
                .orElseThrow(() -> new UserNotFoundException("receiverUserId: " + receiverUserId));

        // Convert the action string to the enum (case‑insensitive). May throw IllegalArgumentException.
        UserAction userAction = UserAction.valueOf(action.toUpperCase());

        // Attempt to find an existing interaction; this is a single DB call.
        java.util.Optional<UserInteraction> existingOpt = userInteractionRepository
                .findByActionPerformerUserIdAndActionReceiverUserId(performer, receiver);

        if (existingOpt.isPresent()) {
            UserInteraction existing = existingOpt.get();
            existing.setAction(userAction);
            existing.setTimestamp(Instant.now());
            userInteractionRepository.save(existing);
        } else {
            UserInteraction userIntr = new UserInteraction();
            userIntr.setActionPerformerUserId(performer);
            userIntr.setActionReceiverUserId(receiver);
            userIntr.setAction(userAction);
            userIntr.setTimestamp(Instant.now());
            userInteractionRepository.save(userIntr);
        }
    }
}




