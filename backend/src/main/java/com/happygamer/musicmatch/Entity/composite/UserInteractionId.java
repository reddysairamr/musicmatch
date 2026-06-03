package com.happygamer.musicmatch.Entity.composite;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class UserInteractionId implements Serializable{
    private String actionReceiverUser ; //receiver of a like or a pass from some other user
    private String actionPerformerUser ; //performer of a like or a pass towards some other user
}
