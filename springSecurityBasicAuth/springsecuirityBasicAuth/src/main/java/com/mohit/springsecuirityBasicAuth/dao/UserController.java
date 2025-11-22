package com.mohit.springsecuirityBasicAuth.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	PasswordEncoder encoder;
	@GetMapping("/users")
	public List<Users> setUser() {
		 return userRepo.findAll();
	}
	
	
	@PostMapping("/signin")
	public Users setUser(@RequestBody Users user) {
		
		user.setPassword(encoder.encode(user.getPassword()));
		 return userRepo.save(user);
	}

}
