package com.bank.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import com.bank.entity.User;
import com.bank.repository.UserRepository;

@Service
public class UserServiceImp1  implements UserService {
	
	 @Autowired
	
	 private UserRepository repository;

	@Override
	public User register(User user) {
		
		return repository.save(user);
	}
	
	@Override
	public String login(String username, String password) {
		// TODO Auto-generated method stub
		 Optional<User> user = repository.findByUsername(username);

	        if (user.isPresent()) {

	            if (user.get().getPassword().equals(password)) {
	                return "Login Successful";
	            }
	        }

	        return "Invalid Username or Password";
	    }
	}


