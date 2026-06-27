package com.bank.service;

import com.bank.entity.User;

public interface UserService {
	
	User register(User user);

    String login(String username, String password);

}
