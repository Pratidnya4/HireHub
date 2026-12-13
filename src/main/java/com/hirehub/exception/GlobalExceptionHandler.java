package com.hirehub.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex){
		
		Map<String, Object> response = Map.of(
				"timestamp",LocalDateTime.now(),
				"status",HttpStatus.NOT_FOUND.value(),
				"error","Not Found",
				"message", ex.getMessage()
				);
		
		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<Map<String,Object>> handleDuplicateResource(DuplicateResourceException ex){
		
		Map<String , Object> response = Map.of(
				"timestamp",LocalDateTime.now(),
				"status", HttpStatus.CONFLICT.value(),
				"error","Conflict",
				"message",ex.getMessage()
				);
		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error ->{
			errors.put(error.getField(), error.getDefaultMessage());
		});
		
		Map<String , Object> response = new HashMap<>();
		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.BAD_REQUEST.value());
		response.put("error", "Validation Failed");
		response.put("message", errors);
		
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
	        IllegalArgumentException ex) {

	    Map<String, Object> response = new HashMap<>();

	    response.put("status", HttpStatus.BAD_REQUEST.value());
	    response.put("error", "Bad Request");
	    response.put("message", ex.getMessage());

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Map<String, Object>> handleAccessDenied(
	        AccessDeniedException ex) {

	    Map<String, Object> response = new HashMap<>();

	    response.put("timestamp", LocalDateTime.now());
	    response.put("status", HttpStatus.FORBIDDEN.value());
	    response.put("error", "Forbidden");
	    response.put("message", ex.getMessage());

	    return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {

	    Map<String, Object> response = new HashMap<>();

	    response.put("timestamp", LocalDateTime.now());
	    response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	    response.put("error", "Internal Server Error");
	    response.put("message", "Something went wrong. Please try again later.");

	    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, Object>> handleResponseStatusException(
	        ResponseStatusException ex) {

	    Map<String, Object> response = new HashMap<>();

	    HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());

	    response.put("timestamp", LocalDateTime.now());
	    response.put("status", status.value());
	    response.put("error", status.getReasonPhrase());
	    response.put("message", ex.getReason());

	    return new ResponseEntity<>(response, status);
	}
}
