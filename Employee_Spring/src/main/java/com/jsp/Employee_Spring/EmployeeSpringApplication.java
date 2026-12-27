package com.jsp.Employee_Spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.jsp")
@EntityScan(basePackages = "com.jsp.Entity")
@EnableJpaRepositories(basePackages = "com.jsp.Repository")
public class EmployeeSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeSpringApplication.class, args);
	}

}
