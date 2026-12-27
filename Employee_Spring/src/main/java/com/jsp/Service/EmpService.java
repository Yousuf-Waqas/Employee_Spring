package com.jsp.Service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Entity.Employee;
import com.jsp.Repository.EmpRepository;

@Service
public class EmpService {
	@Autowired
	EmpRepository empRepository;
	public Employee save(Employee employee) {
		return empRepository.save(employee);
	}
	public List<Employee> saveAll(List<Employee> employees) {
		return empRepository.saveAll(employees);
	}
	public List<Employee> findAll(){
		return empRepository.findAll();
	}
	public Employee findById(int id) {
		Optional<Employee> optionalEmp=empRepository.findById(id);
		return optionalEmp.orElse(null);
	}

}
