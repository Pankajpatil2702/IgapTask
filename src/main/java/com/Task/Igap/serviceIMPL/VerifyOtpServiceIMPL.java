package com.Task.Igap.serviceIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Igap.dto.UserDto;
import com.Task.Igap.dto.VerifyEmailOtpDto;
import com.Task.Igap.entities.User;
import com.Task.Igap.exception.ResourceNotFoundException;
import com.Task.Igap.repositories.UserRepository;
import com.Task.Igap.response.LoginResponse;
import com.Task.Igap.service.VerifyOtpService;

@Service
public class VerifyOtpServiceIMPL implements VerifyOtpService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public LoginResponse verifyEmailOtp(VerifyEmailOtpDto verifyEmailOtpDto) {
		
		User user  = userRepository.findByEmail(verifyEmailOtpDto.getEmail()).orElseThrow(()->
					new ResourceNotFoundException("Email Not Exist..." ));
		
		if(user.getEmailOtp()!=verifyEmailOtpDto.getOtp()) {
			throw new RuntimeException("Invalid Otp....");
		}
		user.setEmailVerify(true);
		  
		 userRepository.save(user);
		LoginResponse loginResponse = new LoginResponse();
		
		loginResponse.setEmail(verifyEmailOtpDto.getEmail());
		loginResponse.setMessage("Email Verified SuccessFully....");
		
		return loginResponse;
	}

}
