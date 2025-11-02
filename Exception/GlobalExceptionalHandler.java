package com.banking.SecureMobileBankingApplication.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.banking.SecureMobileBankingApplication.Dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionalHandler {

	 @ExceptionHandler(UserAlreadyExistsException.class)
	    public ResponseEntity<ErrorResponse> UserAlreadyExist(UserAlreadyExistsException ex) {
		 ErrorResponse error =new ErrorResponse(ex.getMessage(),HttpStatus.ALREADY_REPORTED.value());
	        return new ResponseEntity<>(error, HttpStatus.ALREADY_REPORTED);
	    }
	 @ExceptionHandler(UserNotFoundException.class)
	    public ResponseEntity<ErrorResponse> UserNotFound(UserNotFoundException ex) {
		 ErrorResponse error =new ErrorResponse(ex.getMessage(),HttpStatus.NOT_FOUND.value());
	        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	 }
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponse> handleOtherExceptions(Exception ex) {
		 ErrorResponse error =new ErrorResponse(ex.getMessage(),500);
	        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	 
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
	        Map<String, String> errors = new HashMap<>();

	        ex.getBindingResult().getFieldErrors().forEach(error ->
	            errors.put(error.getField(), error.getDefaultMessage())
	        );

	        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	    }
	 

}
