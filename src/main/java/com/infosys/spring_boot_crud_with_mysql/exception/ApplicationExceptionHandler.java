package com.infosys.spring_boot_crud_with_mysql.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class ApplicationExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException exception){
		
		
		Map<String, String> map = new HashMap<>();
		
		List<ObjectError> errors = exception.getBindingResult().getAllErrors();
		
		for (ObjectError objectError : errors) {
			
			String fieldName = ((FieldError)objectError).getField();
			
			String message = objectError.getDefaultMessage();
			
			map.put(fieldName, message);
			
		}
		
		return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);
	}

}
