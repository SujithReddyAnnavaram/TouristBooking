package com.spring.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.exception.ErrorDetails;
import com.spring.exception.TouristDataError;

@RestControllerAdvice
public class GlobalExceptionalHandler {

	@ExceptionHandler(TouristDataError.class)
	public ResponseEntity<ErrorDetails> GlobalExceptionHandler(TouristDataError errorData){
		ErrorDetails error=new ErrorDetails("NotFound",errorData.getMessage());
		return new ResponseEntity<ErrorDetails>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> except(Exception e){
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}