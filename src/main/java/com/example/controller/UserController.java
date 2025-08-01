package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.User;
import com.example.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/save")
	public ResponseEntity<User> createUser(@RequestBody User user) { //@RequestBody convert json object to java object(jkson)
		
		System.out.println("Receive: "+user);
		User savedUser=userService.createUser(user);
		return ResponseEntity.ok(user);
		
			
	}
	
	@GetMapping("/getall")
	public List<User> getAllUsers(){
		List<User> users=userService.getAllUsers();
		return users;
	}
	@DeleteMapping("/{id}")
	
	public void deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
	}
	@PutMapping("/{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		User updateUser=userService.updateUser(id,user);
		return updateUser;
	}

}
