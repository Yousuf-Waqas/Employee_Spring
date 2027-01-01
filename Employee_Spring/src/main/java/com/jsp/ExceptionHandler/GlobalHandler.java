package com.jsp.ExceptionHandler;

import org.springframework.validation.FieldError;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {
	@ExceptionHandler(EmployeeNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String EmpNotFound(EmployeeNotFoundException emf) {
		return emf.getMessage();
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleValidation(MethodArgumentNotValidException ex) {
		FieldError error = ex.getBindingResult().getFieldError();
		return error != null ? error.getDefaultMessage() : "Validation failed";
	}
	@ExceptionHandler(DepartmentNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String DeptNotFound(DepartmentNotFoundException dnf) {
		return dnf.getMessage();
	}

}
