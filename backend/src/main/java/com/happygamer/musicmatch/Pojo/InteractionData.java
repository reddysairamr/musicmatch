package com.happygamer.musicmatch.Pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Class that maps the incoming interaction request body containing the following: 
 * - performer user Id
 * - receiver user Id
 * - action - like / pass
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InteractionData {
    private String performerUserId ;
    private String receiverUserId ;
    private String action ;
}
