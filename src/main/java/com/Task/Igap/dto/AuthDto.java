package com.Task.Igap.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AuthDto {

	@NotBlank(message = "Email is Required")
	private String email;
	
	@NotNull(message = "Password is Required")
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String password;
}
