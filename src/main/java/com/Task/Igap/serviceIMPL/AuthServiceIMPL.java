package com.Task.Igap.serviceIMPL;

import java.net.UnknownServiceException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Igap.dto.AuthDto;
import com.Task.Igap.entities.User;
import com.Task.Igap.exception.ResourceNotFoundException;
import com.Task.Igap.repositories.UserRepository;
import com.Task.Igap.response.LoginResponse;
import com.Task.Igap.service.AuthService;
@Service
public class AuthServiceIMPL implements AuthService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public LoginResponse userLogin(AuthDto authDto) {
		
		User user = userRepository.findByEmail(authDto.getEmail()).orElseThrow(()->
		new ResourceNotFoundException("Email Not Found"));
		
		if(!user.getPassword().equals(authDto.getPassword())) {
			
			throw new RuntimeException("Invalid Password..!");
		}
		
		LoginResponse loginResponse= new LoginResponse();
		
		loginResponse.setEmail(authDto.getEmail());
		loginResponse.setMessage("Login Successfully");
		
		return loginResponse  		;
	}

}
