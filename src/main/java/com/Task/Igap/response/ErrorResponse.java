package com.Task.Igap.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {

	private int status;
	private String message;
	private LocalDateTime localDateTime;
	
	public ErrorResponse(int status, String message) {
		this.status= status;
		this.message=message;
		this.localDateTime= LocalDateTime.now();
	}
}
