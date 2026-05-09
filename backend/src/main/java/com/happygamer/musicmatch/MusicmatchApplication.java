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
	// @Autowired
	// private UserRepository userRepository ;

	// @Override
	// public void run(String... args) throws Exception {
		
    //     User[] users = new User[]{
    //         new User(null, "reddysairamr", "helloworld123", "sairam", "reddy", "1234567890", "Mumbai", "Maharashtra", "India", "Dalal Steet", LocalDate.of(2002, 1, 1), "like listening to music", null),
    //         new User(null,"anitasharma123", "helloanita@123" ,"anita", "sharma", "9876543210", "Delhi", "Delhi", "India", "Connaught Place", LocalDate.of(1995, 5, 15), "like listening to music", null),
    //         new User(null, "thejohndoe", "internetuser@123", "john", "doe", "5551234567", "Bangalore", "Karnataka", "India", "MG Road", LocalDate.of(1990, 12, 25), "like listening to music", null)
    //     };

	// 	for (int i = 0 ; i < users.length ; i ++){
	// 		userRepository.save(users[i]) ;
	// 	}
	// }

}
