package com.Task.Igap.serviceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Igap.entities.Task;
import com.Task.Igap.exception.DataBaseException;
import com.Task.Igap.exception.ResourceNotFoundException;
import com.Task.Igap.repositories.TaskRepository;
import com.Task.Igap.service.TaskService;

@Service
public class TaskServiceIMPL implements TaskService {

	@Autowired
	private TaskRepository taskRepository;
	
	@Override
	public Task saveTask(Task task) {
		
		try {
			
			return taskRepository.save(task);
			
		} catch (Exception e) {
			
			throw new  DataBaseException("Failed to save task data");
		}
	}

	@Override
	public List<Task> getAllTask() {
		
		try {
			
			return taskRepository.findAll();
			
		} catch (Exception e) {
			
			throw new DataBaseException("Falied to find data due to database error");
		}
	}

	@Override
	public Task getTaskById(int id) {
		// TODO Auto-generated method stub
		return taskRepository.findById(id).orElseThrow(() ->
		new ResourceNotFoundException("Task not found with id: " + id)) ;
	}

	@Override
	public void deleteTask(int id) {
		
		try {
			
			taskRepository.deleteById(id);
			
		} catch (Exception e) {
			
			throw new DataBaseException("Failed to delete due to database error");
		}
		
	}

}
