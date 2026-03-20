package com.Task.Igap.serviceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Igap.entities.User;
import com.Task.Igap.exception.DataBaseException;
import com.Task.Igap.exception.DuplicateException;
import com.Task.Igap.exception.ResourceNotFoundException;
import com.Task.Igap.repositories.UserRepository;
import com.Task.Igap.service.UserService;

@Service
public class UserIMPL implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User saveUser(User user) {
		
		if(userRepository.existsById(user.getEmailOtp())) {
			throw new DuplicateException("user with email" + user.getEmail()+ " already exist");
		}
		
		if(userRepository.existsByMobileNo(user.getMobileNo())) {
			
			throw new DuplicateException("user with mobile no " + user.getMobileNo() + "already exist");
		}
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		
		try {
			
			return userRepository.findAll();
			
		} catch (Exception e) {
			throw new DataBaseException("Failed to save user due to database error");
		}
	}

	@Override
	public User getUserById(int id) {
		// TODO Auto-generated method stub
		return userRepository.findById(id).orElseThrow(()->
		new ResourceNotFoundException("User not found with id: " + id));
	}

	@Override
	public void deleteUserById(int id) {
		
		try {
			
			userRepository.deleteById(id);
			
		} catch (Exception e) {
			throw new DataBaseException("Failed to delete due to database error");
		}
	}

}
