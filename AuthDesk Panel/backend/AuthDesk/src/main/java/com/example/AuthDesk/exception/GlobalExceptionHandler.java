package com.example.AuthDesk.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.AuthDesk.dto.ErrorDto;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DataExistsException.class)
	@ResponseStatus(code = HttpStatus.CONFLICT)
	public ErrorDto handle(DataExistsException exception) {
		return new ErrorDto(exception.getMessage());
	}
	
	@ExceptionHandler(DataNotFoundException.class)
	@ResponseStatus(code = HttpStatus.CONFLICT)
	public ErrorDto handle(DataNotFoundException exception) {
		return new ErrorDto(exception.getMessage());
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	public ErrorDto handle(MethodArgumentNotValidException exception) {
		Map<String, String> errors =  new HashMap<String, String>();
		for (FieldError error : exception.getBindingResult().getFieldErrors()) {
			errors.put(error.getField(), error.getDefaultMessage());
		}
		return new ErrorDto(errors);
	}
	
	@ExceptionHandler(UnauthorizedAccessException.class)
	@ResponseStatus(code = HttpStatus.CONFLICT)
	public ErrorDto handle(UnauthorizedAccessException exception) {
		return new ErrorDto(exception.getMessage());
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(code = HttpStatus.CONFLICT)
	public ErrorDto handle(IllegalArgumentException exception) {
		return new ErrorDto(exception.getMessage());
	}

}
