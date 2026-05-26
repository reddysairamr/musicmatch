package com.happygamer.musicmatch.Pojo;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginRequestData {
    @NotBlank(message = "Username cannot be blank and must be unique")
    private String username ;

    @NotBlank(message = "Password cannot be blank")
    private String password ;
}
