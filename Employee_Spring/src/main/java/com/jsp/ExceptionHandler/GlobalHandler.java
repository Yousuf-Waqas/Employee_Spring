package com.jsp.ExceptionHandler;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public String EmpNotFound(EmployeeNotFoundException emf) {
		return emf.getMessage();
	}
	

}
