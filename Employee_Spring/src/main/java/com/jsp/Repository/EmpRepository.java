package com.jsp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Integer>{
	List<Employee> findAllByOrderByIdAsc();
}
