package com.maxwellluan.events.controllers.handlers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.maxwellluan.events.dto.ErrorDTO;
import com.maxwellluan.events.exceptions.ResourceNotFoundException;

@ControllerAdvice
public class ControllerExceptionHandler {

	@ExceptionHandler(value = ResourceNotFoundException.class)
	public ResponseEntity<ErrorDTO> handleResourceNotFoundException(ResourceNotFoundException e){
		return ResponseEntity.status(404).body(new ErrorDTO(e.getMessage()));
	}
}
