package com.training.userservice.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.training.userservice.model.User;

@RestController
public class UserController {

	// In-memory user list acting as a mock database.
	// This resets every time the application restarts.
	List<User> usr = new ArrayList<>();

	public UserController() {

		// Preloading sample users for testing API behavior.
		usr.add(new User(1, "John", "Hyd"));
		usr.add(new User(2, "Tony", "Bang"));
		usr.add(new User(3, "james", "Chennai"));
		usr.add(new User(4, "Sonu", "pune"));
		usr.add(new User(5, "Rocky", "Mumbai"));

	}

	// Simple health-check endpoint to verify the controller is responding.
	@RequestMapping("/greet")
	public String greet() {
		return "Hello World !!";
	}

	// Returns a static user object; used mainly for demonstration.
	@RequestMapping("/user")
	public User getUser() {
		return new User(1, "Rohan", "Hyd");
	}

	// Returns all users currently stored in the in-memory list.
	@RequestMapping("/users")
	public List<User> getUsers() {
		return usr;
	}

	// Retrieves a user based on their unique ID.
	// If the ID does not exist, an exception is thrown with a clear message.
	@RequestMapping("/user/{uid}")
	public User getUserById(@PathVariable int uid) {
		return usr.stream()
				  .filter(u -> u.getUid() == uid)
				  .findFirst()
				  .orElseThrow(() -> new RuntimeException("User not Found With uid: " + uid));
	}

	// Fetches a user based on username (case-insensitive).
	// Ensures the API is user-friendly even with different text cases.
	@RequestMapping("/username/{uname}")
	public User getUserByName(@PathVariable String uname) {
		return usr.stream()
				  .filter(u -> u.getUname().equalsIgnoreCase(uname))
				  .findFirst()
				  .orElseThrow(() -> new RuntimeException("User not Found With name: " + uname));
	}

	// Adds a new user to the in-memory list.
	// After adding, it verifies that the user was successfully stored.
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public User insertUser(@RequestBody User user) {
		usr.add(user);

		return usr.stream()
				  .filter(u -> u.getUid() == user.getUid())
				  .findFirst()
				  .orElseThrow(() -> new RuntimeException("Unable to save user"));
	}

	// Updates an existing user's fields selectively.
	// Only non-null fields from the request body are applied.
	// Prevents accidental overwriting of existing data.
	@RequestMapping(value = "/update/{uid}", method = RequestMethod.PUT)
	public User updateUser(@PathVariable int uid, @RequestBody User ur) {

		// Locate the existing user or fail fast if not found.
		User existing = usr.stream()
						   .filter(u -> u.getUid() == uid)
						   .findFirst()
						   .orElseThrow(() -> new RuntimeException("User Not Found with id: " + uid));

		// Update only the fields provided by the client.
		if (ur.getUname() != null) {
			existing.setUname(ur.getUname());
		}

		if (ur.getAddress() != null) {
			existing.setAddress(ur.getAddress());
		}

		return existing;  // Updated user instance.
	}
	
	
	@RequestMapping(value="/delete/{uid}",method = RequestMethod.DELETE)
	public String deleteUser(@PathVariable int uid)
	{
		User existing = usr.stream()
		  .filter(u -> u.getUid() == uid)
		  .findFirst()
		  .orElseThrow(() -> new RuntimeException("User not Found With uid: " + uid));
		
		usr.remove(existing);
		return "User Deleted With Id:: " +uid;
		
		
	}

}
