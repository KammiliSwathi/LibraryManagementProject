package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.User;
import com.bank.service.UserService;

@RestController
@RequestMapping("/auth")

public class UserController {
	

	 @Autowired
	    private UserService service;

	    @PostMapping("/register")
	    public User register(@RequestBody User user) {
	        return service.register(user);
	    }

	    @PostMapping("/login")
	    public String login(@RequestBody User user) {
	        return service.login(user.getUsername(), user.getPassword());
	    }

}
