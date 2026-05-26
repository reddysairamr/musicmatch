package com.happygamer.musicmatch.Entity;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.happygamer.musicmatch.Entity.composite.UserAction;
import com.happygamer.musicmatch.Entity.composite.UserInteractionId;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "User_interaction")
@IdClass(UserInteractionId.class)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserInteraction {
    @Id
    @ManyToOne(optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User actionReceiverUserId ; //receiver of a like or a pass from some other user
    
    @Id
    @ManyToOne(optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User actionPerformerUserId ; //performer of a like or a pass towards some other user

    @Column(name = "user_action")
    @Enumerated(EnumType.STRING)
    private UserAction action ;

    @Column(name = "action_timestamp")
    @CreationTimestamp
    private Instant timestamp ;
    
}
