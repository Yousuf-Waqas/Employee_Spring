package com.jsp.Service;



import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Dto.EmployeeResponse;
import com.jsp.Entity.Department;
import com.jsp.Entity.Employee;
import com.jsp.ExceptionHandler.DepartmentNotFoundException;
import com.jsp.ExceptionHandler.EmployeeNotFoundException;
import com.jsp.Repository.DeptRepository;
import com.jsp.Repository.EmpRepository;

@Service
public class EmpService {
	@Autowired
	EmpRepository empRepository;
	@Autowired
	DeptRepository deptRepository;
	public Employee save(Employee employee) {
		return empRepository.save(employee);
	}
	public List<Employee> saveAll(List<Employee> employees) {
		return empRepository.saveAll(employees);
	}
	public List<Employee> findAll(){
		return empRepository.findAllByOrderByIdAsc();
	}
//	public Employee findById(int id) {
//		Optional<Employee> optionalEmp=empRepository.findById(id);
//		return optionalEmp.orElse(null);
//	}
	//adding runtime exception because when searching by id its returning default values for id which is not there
	public Employee findById(int id) {
	    Optional<Employee> optionalEmp = empRepository.findById(id);
	    return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
	}
	public List<Employee> findByName(String name){
		List<Employee> list= empRepository.findByName(name);
		if(list.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee found with this name: "+name);
		}
		return list;
	}
	public Employee updateAll(int id, Employee editEmp) {
		Employee existing=findById(id);
		if(editEmp.getAge()!=null) {
			existing.setAge(editEmp.getAge());
		}
		if(editEmp.getSalary()!=0) {
			existing.setSalary(editEmp.getSalary());
		}
		if(editEmp.getName()!=null) {
			existing.setName(editEmp.getName());
		}
		if(editEmp.getMobile()!=null) {
			existing.setMobile(editEmp.getMobile());
		}
		return empRepository.save(existing);
	}
	public Employee partialUpdateSalary(int id, long salary) {
	    Employee existing = findById(id); 
	    existing.setSalary(salary);
	    return empRepository.save(existing);
	}
	
	public void deleteById(int id) {
		Employee existing=findById(id);
		empRepository.delete(existing);
	}
	public void deleteAll() {
		empRepository.deleteAll();
	}
	public List<Employee> findBySalaryGreaterThan(long salary){
		List<Employee>list= empRepository.findBySalaryGreaterThan(salary);
		if(list.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee found with salary greater than "+salary);
		}
		return list;
	}
	public List<Employee> findBySalaryLessThan(long salary){
		return empRepository.findBySalaryLessThan(salary);
	}
	public List<Employee> findBySalaryBetween(long min,long max){
		List<Employee> list = empRepository.findBySalaryBetween(min, max);
		if (list.isEmpty()) {
			throw new EmployeeNotFoundException("No employee found with salary between " + min + " and " + max);
		}
		return list;
		}
	public Employee updateDept(int id,int deptId) {
		Employee existing=findById(id);
		Department dept=deptRepository.findById(deptId).orElseThrow(()-> new DepartmentNotFoundException("Department not found with id: " + deptId));
		existing.setDept(dept);
		return empRepository.save(existing);
	}
	//to see the dept in the employee data we are connecting
	//EmpResponse to our service to see out emp dept also 
	public EmployeeResponse getEmployeeDtoById(int id) {
	    Employee emp = findById(id); // existing method

	    EmployeeResponse dto = new EmployeeResponse();
	    dto.setId(emp.getId());
	    dto.setName(emp.getName());
	    dto.setEmail(emp.getEmail());
	    dto.setSalary(emp.getSalary());

	    if (emp.getDept() != null) {
	        dto.setDeptId(emp.getDept().getDept_id());
	        dto.setDeptName(emp.getDept().getDeptName());
	        dto.setLocation(emp.getDept().getLocation());
	    }
	    return dto;
	}

	public List<EmployeeResponse> getAllEmployeeDtos() {
	    List<Employee> list = empRepository.findAll();
	    List<EmployeeResponse> result = new ArrayList<>();

	    for (Employee emp : list) {
	        EmployeeResponse dto = new EmployeeResponse();
	        dto.setId(emp.getId());
	        dto.setName(emp.getName());
	        dto.setEmail(emp.getEmail());
	        dto.setSalary(emp.getSalary());

	        if (emp.getDept() != null) {
	            dto.setDeptId(emp.getDept().getDept_id());
	            dto.setDeptName(emp.getDept().getDeptName());
	            dto.setLocation(emp.getDept().getLocation());
	        }
	        result.add(dto);
	    }
	    return result;
	}
		
	
	

}
