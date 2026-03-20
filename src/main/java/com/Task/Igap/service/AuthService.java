package com.Task.Igap.service;

import com.Task.Igap.dto.AuthDto;
import com.Task.Igap.dto.UserDto;
import com.Task.Igap.response.LoginResponse;

public interface AuthService {
	
	LoginResponse userLogin(AuthDto authDto);

}
