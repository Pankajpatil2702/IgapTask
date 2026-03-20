package com.Task.Igap.service;

import java.util.List;

import com.Task.Igap.entities.Task;

public interface TaskService {
	
	Task saveTask(Task task);
	
	List<Task> getAllTask();
	
	Task getTaskById(int id);
	
	void deleteTask(int id);

}
