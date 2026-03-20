package com.Task.Igap.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Task.Igap.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        
        ex.getBindingResult()
          .getFieldErrors() 
          .forEach(error ->
              errors.put(error.getField(), error.getDefaultMessage()) 
          );
        
        return new ResponseEntity<>(errors, HttpStatus.INTERNAL_SERVER_ERROR );
    }
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
		
		
		ErrorResponse errorResponse = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage()
			);
		
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(DataBaseException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseException(
            DataBaseException ex) {
		
		ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage()     // Database error message
               	 // Error occurrence time
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
	
	@ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ErrorResponse>handleDuplicate(DuplicateException ex){
    	
    	 // Create a custom error response object
        // It contains:
        // 1. HTTP status code (409 - Conflict)
        // 2. Error message explaining the duplicate issue
        // 3. Timestamp when the error occurred
    	ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage()
                     );
    	 // Return the error response to the client
    	return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    	
    }
	
	
}
