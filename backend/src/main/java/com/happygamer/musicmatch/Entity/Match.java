package com.happygamer.musicmatch.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Matches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String matchId ;

    @ManyToOne
    @JoinColumn(name = "user_a_id")
    private User userA ;

    @ManyToOne
    @JoinColumn(name = "user_b_id")
    private User userB ;

    @Column(name = "total_match_score")
    private Double totalMatchScore ;

    //TODO: implement a timestamp that shows when match score computation was done 
}
