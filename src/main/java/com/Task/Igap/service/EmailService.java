package com.Task.Igap.service;

import com.Task.Igap.dto.EmailRequest;
import com.Task.Igap.response.EmailResponse;

public interface EmailService {
	
	EmailResponse sendEmail(EmailRequest emailRequest);	

}
