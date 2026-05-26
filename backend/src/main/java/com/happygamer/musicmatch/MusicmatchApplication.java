package com.happygamer.musicmatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MusicmatchApplication  {

	public static void main(String[] args) {
		SpringApplication.run(MusicmatchApplication.class, args);
	}

}
