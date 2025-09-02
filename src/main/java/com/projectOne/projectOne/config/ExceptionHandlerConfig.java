package com.projectOne.projectOne.config;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.projectOne.projectOne.exceptions.ExceptionStucture;
import com.projectOne.projectOne.exceptions.NotFoundException;

@RestControllerAdvice
public class ExceptionHandlerConfig { //extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity notFOundException(NotFoundException notFoundException)
	{
		ExceptionStucture stucture = new ExceptionStucture();
		stucture.setMessage(notFoundException.getMessage());
		stucture.setSeverity(4);
		return new ResponseEntity(stucture, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex) {

		ExceptionStucture stucture = new ExceptionStucture();
		stucture.setMessage(ex.getMessage());
		stucture.setSeverity(4);
		return new ResponseEntity(stucture, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleAllExceptions(
			Exception ex) {
		ExceptionStucture stucture = new ExceptionStucture();
		stucture.setMessage(ex.getMessage());
		stucture.setSeverity(4);
		return new ResponseEntity(stucture, HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
