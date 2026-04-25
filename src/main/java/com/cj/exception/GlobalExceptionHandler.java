package com.cj.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", ex.getMessage()));
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> handleDbException(DataIntegrityViolationException ex) {

		String msg = "Duplicate value";

		if (ex.getMostSpecificCause().getMessage().contains("uk_user_email")) {
			msg = "Email already registered";
		} else if (ex.getMostSpecificCause().getMessage().contains("uk_user_username")) {
			msg = "Username already exists";
		}

		return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", msg));
	}
}