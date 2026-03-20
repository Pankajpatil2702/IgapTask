package com.Task.Igap.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "tasks")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private LocalDate taskDate;
	private LocalTime taskTIme;
	private String Duration;
	private String subject;
	private String taskDetails;
	
	private TaskStatus taskStatus;
	
	@ManyToOne
	@JoinColumn(name =("userId"))
	@JsonIgnoreProperties(value= "userid" , allowSetters = true)
	private User userid;
	
	
	
	
}
