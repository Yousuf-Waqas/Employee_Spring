package com.jsp.ExceptionHandler;

public class EmployeeNotFoundException extends RuntimeException {
	public EmployeeNotFoundException(String message) {
		super(message);
	}
	public EmployeeNotFoundException() {
		super("Employee Not Found in the database");
	}
}
