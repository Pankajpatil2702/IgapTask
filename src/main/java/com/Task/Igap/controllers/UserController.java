package com.Task.Igap.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Igap.dto.UserDto;
import com.Task.Igap.entities.User;
import com.Task.Igap.service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/regsiter")
	public ResponseEntity<User> saveUser(@RequestBody UserDto userDto){
		
		User user = new User();
		user.setName(userDto.getName());
		user.setMobileNo(userDto.getMobileNo());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		
		
		User saveAllUser = userService.saveUser(user);
		
		return new ResponseEntity<>(saveAllUser, HttpStatus.CREATED);
	}

	
}
