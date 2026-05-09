package com.happygamer.musicmatch;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.happygamer.musicmatch.Entity.User;
import com.happygamer.musicmatch.Repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


@SpringBootTest
@AutoConfigureMockMvc
class MusicmatchApplicationTests {

	@Autowired
	private MockMvc mockMvc ;

	@Autowired
	private UserRepository userRepository ;
	
	private ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule()) ;

	List<User> testUsers = new ArrayList<>() ;

	@BeforeEach
	void populateUsersList() { 
		User user1 = new User() ;
		User user2 = new User() ;
		User user3 = new User() ;
		
		user1.setId("1");
		user1.setFirstName("John");
		user1.setLastName("Doe");
		user1.setMobileNumber("1234567890");
		user1.setCity("New York");
		user1.setCountry("USA");
		user1.setState("NY");
		user1.setStreetAddress("123 Main St");
		user1.setDateOfBirth(LocalDate.of(1990, 1, 1));

		user2.setId("2");
		user2.setFirstName("Jane");
		user2.setLastName("Smith");
		user2.setMobileNumber("2345678901");
		user2.setCity("Los Angeles");
		user2.setCountry("USA");
		user2.setState("CA");
		user2.setStreetAddress("456 Elm St");
		user2.setDateOfBirth(LocalDate.of(1985, 5, 15));

		user3.setId("3");
		user3.setFirstName("Alice");
		user3.setLastName("Johnson");
		user3.setMobileNumber("3456789012");
		user3.setCity("Chicago");
		user3.setCountry("USA");
		user3.setState("IL");
		user3.setStreetAddress("789 Oak St");
		user3.setDateOfBirth(LocalDate.of(1992, 12, 20));

		testUsers.add(user1) ;
		testUsers.add(user2) ;
		testUsers.add(user3) ;
	}

	@BeforeEach
	void setup(){
		for (int i = 0 ; i < testUsers.size() ; i ++){
			userRepository.save(testUsers.get(i));
		}
	}

	@AfterEach
	void clear() {
		userRepository.deleteAll();
	}

	@Test
	public void getUserByIdTest() throws Exception {
		//when ID is present in the database
		RequestBuilder request1 = MockMvcRequestBuilders.get("/users/1") ;

		mockMvc.perform(request1)
			.andExpect(status().is2xxSuccessful())
			.andExpect(content().contentType(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.firstName").value(testUsers.get(0).getFirstName())) 
			.andExpect(jsonPath("$.lastName").value(testUsers.get(0).getLastName())) 
			.andExpect(jsonPath("$.mobileNumber").value(testUsers.get(0).getMobileNumber())) 
			.andExpect(jsonPath("$.city").value(testUsers.get(0).getCity())) 
			.andExpect(jsonPath("$.state").value(testUsers.get(0).getState()))
			.andExpect(jsonPath("$.country").value(testUsers.get(0).getCountry()))
			.andExpect(jsonPath("$.streetAddress").value(testUsers.get(0).getStreetAddress()))
			.andExpect(jsonPath("$.dateOfBirth").value(testUsers.get(0).getDateOfBirth().toString())) ;

		//When ID is not present in the database
		RequestBuilder request2 = MockMvcRequestBuilders.get("/users/4") ;

		mockMvc.perform(request2)
			.andExpect(status().isNotFound())
			.andExpect(jsonPath("$.message[0]").value("The id '4' does not exist in our records.")) ;

	}

	@Test
	public void getAllUsersTest() throws Exception {
		RequestBuilder request = MockMvcRequestBuilders.get("/users/all");

		mockMvc.perform(request)
			.andExpect(status().is2xxSuccessful())
			.andExpect(content().contentType(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$[0].firstName").value("John"))
			.andExpect(jsonPath("$[0].lastName").value("Doe"))
			.andExpect(jsonPath("$[0].mobileNumber").value("1234567890"))
			.andExpect(jsonPath("$[0].city").value("New York"))
			.andExpect(jsonPath("$[0].state").value("NY"))
			.andExpect(jsonPath("$[0].country").value("USA"))
			.andExpect(jsonPath("$[0].streetAddress").value("123 Main St"))
			.andExpect(jsonPath("$[0].dateOfBirth").value("1990-01-01"))
			.andExpect(jsonPath("$[1].firstName").value("Jane"))
			.andExpect(jsonPath("$[1].lastName").value("Smith"))
			.andExpect(jsonPath("$[1].mobileNumber").value("2345678901"))
			.andExpect(jsonPath("$[1].city").value("Los Angeles"))
			.andExpect(jsonPath("$[1].state").value("CA"))
			.andExpect(jsonPath("$[1].country").value("USA"))
			.andExpect(jsonPath("$[1].streetAddress").value("456 Elm St"))
			.andExpect(jsonPath("$[1].dateOfBirth").value("1985-05-15"))
			.andExpect(jsonPath("$[2].firstName").value("Alice"))
			.andExpect(jsonPath("$[2].lastName").value("Johnson"))
			.andExpect(jsonPath("$[2].mobileNumber").value("3456789012"))
			.andExpect(jsonPath("$[2].city").value("Chicago"))
			.andExpect(jsonPath("$[2].state").value("IL"))
			.andExpect(jsonPath("$[2].country").value("USA"))
			.andExpect(jsonPath("$[2].streetAddress").value("789 Oak St"))
			.andExpect(jsonPath("$[2].dateOfBirth").value("1992-12-20"))
			.andExpect(jsonPath("$.size()").value(3)) ;
	}

	@Test
	public void createUserTest() throws Exception{
		User newUser = new User() ;
		newUser.setFirstName("Sairam");
		newUser.setLastName("Reddy");
        newUser.setMobileNumber("9860703796");
        newUser.setStreetAddress("Beed Bypass");
        newUser.setCity("Chh. Sambhajinagar");
        newUser.setState("Maharashtra");
        newUser.setCountry("India");
        newUser.setDateOfBirth(LocalDate.of(2002, 4, 15));
		
		RequestBuilder request1 = MockMvcRequestBuilders.post("/user")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(newUser)) ;

		mockMvc.perform(request1)
			.andExpect(status().isCreated()) ;
	}

	@Test
	public void createInvalidUserTest() throws Exception {
		User invalidUser = new User() ;
		invalidUser.setFirstName("     ");
		invalidUser.setLastName("Reddy");
        invalidUser.setMobileNumber("    ");
        invalidUser.setStreetAddress("Beed Bypass");
        invalidUser.setCity("Chh. Sambhajinagar");
        invalidUser.setState("Maharashtra");
        invalidUser.setCountry("India");
        invalidUser.setDateOfBirth(LocalDate.of(2002, 4, 15));

		RequestBuilder request = MockMvcRequestBuilders.post("/user")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(invalidUser)) ;

		
		mockMvc.perform(request)
			.andExpect(status().isBadRequest()) ;
	}

	@Test
	public void updateUserByIdTest() throws Exception {

		User newUser = new User() ;
		newUser.setFirstName("John");
		newUser.setLastName("Snow");
        newUser.setMobileNumber("9860703796");
        newUser.setStreetAddress("Beed Bypass");
        newUser.setCity("The Wall");
        newUser.setState("North");
        newUser.setCountry("Westeros");
        newUser.setDateOfBirth(LocalDate.of(2002, 4, 15));
		newUser.setId("1");

		RequestBuilder request = MockMvcRequestBuilders.put("/users/1")
			.content(objectMapper.writeValueAsString(newUser)) 
			.contentType(MediaType.APPLICATION_JSON) ;

		mockMvc.perform(request)
			.andExpect(status().is2xxSuccessful())
			.andExpect(jsonPath("$.lastName").value("Snow"))
			.andExpect(jsonPath("$.city").value("The Wall"))
			.andExpect(jsonPath("$.state").value("North"))
			.andExpect(jsonPath("$.country").value("Westeros")) ;
	}
}
