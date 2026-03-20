package com.Task.Igap.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
public class UserDto {
	
	@NotBlank(message = "Name is Required")
	private String name;
	
	@NotBlank(message = "Mobile No is Required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
	private Long mobileNo;
	
	@NotBlank(message = "Email No is Required")
	@Email(message = "Invalid Email Format")
	private String email;
	
	@NotBlank(message = "Password is Required")
    @Size(min = 6, message = "Password must be at least 6 characters")
	private String password;
	
	
	
}
