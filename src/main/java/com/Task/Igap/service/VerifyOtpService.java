package com.Task.Igap.service;

import com.Task.Igap.dto.VerifyEmailOtpDto;
import com.Task.Igap.response.LoginResponse;

public interface VerifyOtpService {

	LoginResponse verifyEmailOtp(VerifyEmailOtpDto verifyEmailOtpDto);
}
