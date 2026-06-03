package com.happygamer.musicmatch.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.happygamer.musicmatch.Pojo.InteractionData;
import com.happygamer.musicmatch.Service.generic.UserInteractionService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "*")
public class UserInteractionController {
    @Autowired
    private UserInteractionService userInteractionService ;
    
    @PostMapping("/interactions")
    public  ResponseEntity<Void> receiveInteraction(@RequestBody InteractionData interactionData){
        String performerUserId = interactionData.getPerformerUserId() ;
        String receiverUserId = interactionData.getReceiverUserId() ;
        String action = interactionData.getAction() ;
        
        // Basic validation of path variables
        if (performerUserId == null || performerUserId.isBlank()
                || receiverUserId == null || receiverUserId.isBlank() || action == null || action.isBlank()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        try {
            userInteractionService.storeAction(performerUserId, receiverUserId, action);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (IllegalArgumentException iae) {
            // Thrown when the action string does not match any enum constant
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            // Unexpected errors
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
