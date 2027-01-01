package com.jsp.ExceptionHandler;

public class DepartmentNotFoundException extends RuntimeException {
	public DepartmentNotFoundException(String message) {
		super(message);
	}

	public DepartmentNotFoundException() {
		super("Department Not Found in the database");
	}
}