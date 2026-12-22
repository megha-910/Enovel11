package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.repos.Userrepo;


@Service
public class Userservice {
	
	 @Autowired
	    private Userrepo userRepository;

	    // Get user by ID
	    public User getUser(Long id) {
	        return userRepository.findById(id)
	                .orElse(null);
	    }
	    // Get all users
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	     // Delete user
	    public boolean deleteUser(Long id) {
	        if (!userRepository.existsById(id)) {
	            return false;
	        }
	        userRepository.deleteById(id);
	        return true;
	    }
	

}
