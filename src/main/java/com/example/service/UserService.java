package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.User;
import com.example.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;

	public User createUser(User user) {
		
		return userRepository.save(user);
		
	}
	
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		userRepository.deleteById(id);
	}

	public User updateUser(Long id, User user) {
		// TODO Auto-generated method stub
		User existinguser=userRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("user is not present"));
		existinguser.setName(user.getName());
		existinguser.setEmail(user.getEmail());
		existinguser.setPhoneNo(user.getPhoneNo());
		
		return existinguser;
	}
}
