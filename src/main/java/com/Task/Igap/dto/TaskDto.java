package com.Task.Igap.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import com.Task.Igap.entities.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskDto {
	
	@NotNull(message = "Task Date is Required")
	private LocalDate taskDate;
	
	@NotNull(message = "Task Time is Required")
	private LocalTime taskTIme;
	
	@NotBlank(message = "Duration is Required")
	private String Duration;
	
	@NotBlank(message = "Subject is Required")
	private String subject;
	
	@NotBlank(message = "Task Details is Required")
	private String taskDetails;
	
	@NotNull(message = "Task Status is required")
	private TaskStatus taskStatus;
	
	@NotNull(message = "User ID is required")
	private int userid;

	
}
