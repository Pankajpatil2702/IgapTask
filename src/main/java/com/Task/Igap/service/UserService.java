package com.Task.Igap.service;

import java.util.List;

import com.Task.Igap.entities.User;

public interface UserService {
	
	User saveUser(User user);
	
	List<User> getAllUser();
	
	User getUserById(int id);
	
	void deleteUserById(int id);

}
