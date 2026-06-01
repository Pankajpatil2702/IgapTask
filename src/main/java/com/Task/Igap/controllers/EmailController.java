package com.Task.Igap.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Igap.dto.EmailRequest;
import com.Task.Igap.dto.VerifyEmailOtpDto;
import com.Task.Igap.response.EmailResponse;
import com.Task.Igap.response.LoginResponse;
import com.Task.Igap.service.EmailService;
import com.Task.Igap.service.VerifyOtpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class EmailController {
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private VerifyOtpService verifyOtpService;
	
	@PostMapping("/email-send")
	public ResponseEntity<EmailResponse> sendEmail(@RequestBody EmailRequest emailRequest){
		
		EmailResponse  response = emailService.sendEmail(emailRequest);
		
		return ResponseEntity.ok(response);
	} 
	
	@PostMapping("/verify-email-otp")
	public LoginResponse LoginResponse(@Valid @RequestBody VerifyEmailOtpDto verifyEmailOtpDto) {
		
		return verifyOtpService.verifyEmailOtp(verifyEmailOtpDto);
	} 

}
