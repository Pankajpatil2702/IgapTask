package com.Task.Igap.serviceIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.Task.Igap.dto.EmailRequest;
import com.Task.Igap.entities.User;
import com.Task.Igap.exception.ResourceNotFoundException;
import com.Task.Igap.repositories.UserRepository;
import com.Task.Igap.response.EmailResponse;
import com.Task.Igap.service.EmailService;
import com.Task.Igap.service.GenerateOtp;

@Service
public class EmailServiceIMPL implements EmailService {

	@Autowired
	private JavaMailSender javaMailSender;
	
	@Autowired
	private GenerateOtp generateOtp;
	
	@Autowired
	private UserRepository userRepository;
	 
	@Override
	public EmailResponse sendEmail(EmailRequest emailRequest) {
		
		EmailResponse response = new EmailResponse();
		
		int otp = generateOtp.generateRandomOtp();
		
		
		User user = userRepository.findByEmail(emailRequest.getTo()).orElseThrow(()->
			new ResourceNotFoundException("User not found with this email: " + emailRequest.getTo()));
		user.setEmailOtp(otp);
		userRepository.save(user);
		
				
				
		try {
			
			SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
			
			simpleMailMessage.setTo(emailRequest.getTo());
			simpleMailMessage.setSubject("Send Otp");
			simpleMailMessage.setText("Your Email Verification Opt is " + otp);
			
			javaMailSender.send(simpleMailMessage);
			
			response.setMessage("Email Send Successfully.....");
			response.setSuccess(true);
			
			
			
		} catch (Exception e) {
			 
			 response.setMessage("Email Faile To Send");
			 response.setSuccess(false);
		}
		return response;
		
	}

}
