package com.jsp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Entity.Department;

public interface DeptRepository extends JpaRepository<Department, Integer>{

}
