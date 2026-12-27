package com.jsp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Integer>{

}
