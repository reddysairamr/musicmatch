package com.happygamer.musicmatch.Entity;

import java.time.LocalDate ;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private String id ;

    @NotBlank(message = "Username cannot be blank and must be unique")
    @Column(name = "username", nullable = false, unique = true)
    private String username ;

    @NotBlank(message = "Password cannot be left blank")
    @Column(name = "password")
    private String hashedPassword ; 

    @NotBlank(message = "First name cannot be blank")
    @Column(name = "first_name", nullable = false) 
    private String firstName ;

    @NotBlank(message = "Last name cannot be blank") 
    @Column(name = "last_name", nullable = false)
    private String lastName ;

    @NotBlank(message = "Mobile number cannot be blank")
    @Column(name = "mobile_number", nullable = false)
    private String mobileNumber ;

    @NotBlank(message = "City cannot be blank") 
    @Column(name = "city", nullable = false)
    private String city ;

    @NotBlank(message = "State cannot be blank")
    @Column (name = "state", nullable = false)
    private String state ;

    @NotBlank(message = "Country cannot be blank")
    @Column(name = "country", nullable = false)
    private String country ;

    @NotBlank(message = "Street Address cannot be blank")
    @Column(name = "street_address", nullable = false)
    private String streetAddress ;

    @DateTimeFormat(pattern = "YYYY-MM-DD")
    @Column(name = "dob", nullable = false)
    private LocalDate dateOfBirth ;

    @Column(name = "user_bio")
    private String userBio ;
    
    @OneToOne(optional = true, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "music_pref_id", referencedColumnName = "id", nullable = true)
    private MusicPreference musicPreference ;
}
