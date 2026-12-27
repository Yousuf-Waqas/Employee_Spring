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
//	public Employee findById(int id) {
//		Optional<Employee> optionalEmp=empRepository.findById(id);
//		return optionalEmp.orElse(null);
//	}
	//adding runtime exception because when searching by id its returning default values for id which is not there
	public Employee findById(int id) {
	    Optional<Employee> optionalEmp = empRepository.findById(id);
	    return optionalEmp.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
	}
	public Employee updateAll(int id, Employee editEmp) {
		Employee exsisting=findById(id);
		if(editEmp.getAge()!=null) {
		exsisting.setAge(editEmp.getAge());
		}
		if(editEmp.getSalary()!=0) {
		exsisting.setSalary(editEmp.getSalary());
		}
		if(editEmp.getName()!=null) {
		exsisting.setName(editEmp.getName());
		}
		if(editEmp.getMobile()!=null) {
		exsisting.setMobile(editEmp.getMobile());
		}
		return empRepository.save(exsisting);
	}
	public Employee partialUpdateSalary(int id, long salary) {
	    Employee existing = findById(id); 
	    existing.setSalary(salary);
	    return empRepository.save(existing);
	}

}
