package com.jsp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Entity.Department;
import com.jsp.Service.DeptService;
@RestController
@RequestMapping("/department")
public class DeptController {
	@Autowired
	private DeptService deptService ;
	@PostMapping("/saveDept")
	public Department save(@RequestBody Department department) {
		return deptService.save(department);
	}
	@GetMapping("/findAllDept")
	public List<Department> findAllDept() {
		return deptService.findAllDept();
	}
}
