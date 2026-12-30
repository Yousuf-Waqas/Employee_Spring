package com.jsp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Entity.Department;
import com.jsp.Repository.DeptRepository;

@Service
public class DeptService {
	@Autowired
	DeptRepository deptRepository;
	public Department save(Department department) {
		return deptRepository.save(department);
	}
	public List<Department> findAllDept(){
		return deptRepository.findAll();
	}
	
}
