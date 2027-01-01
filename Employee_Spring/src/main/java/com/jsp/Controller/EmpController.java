package com.jsp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Dto.EmployeeResponse;
import com.jsp.Entity.Employee;

import com.jsp.Service.EmpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmpController {
	@Autowired
	private EmpService empService;
	@PostMapping("/save1")
	public Employee save(@Valid @RequestBody Employee employee) {
		return empService.save(employee);
	}
	@PostMapping("/saveAll")
	public List<Employee> saveAll(@RequestBody List<Employee> employees) {
		return empService.saveAll(employees);
	}
	@GetMapping("/findAll")
//	public List<Employee> findAll(){
	public List<EmployeeResponse> findAll() {
//		return empService.findAll();
		return empService.getAllEmployeeDtos();
	}
	@GetMapping("/findbyId/{id}")
//	public Employee findById(@PathVariable int id) {
//		return empService.findById(id);
	public EmployeeResponse findById(@PathVariable int id) {
		return empService.getEmployeeDtoById(id);
	}
	@GetMapping("/findByName/{name}")
	public List<Employee> findByName(@PathVariable String name){
		return empService.findByName(name);
	}
	@PutMapping("/updateAll/{id}")
	public Employee updateAll(@PathVariable int id,@Valid @RequestBody Employee UpdateEmp) {
		return empService.updateAll(id,UpdateEmp);
	}
	
	@PatchMapping("/partialUpdate/{id}/salary")
	public Employee partialUpdateSalary(@PathVariable int id, @RequestParam long salary) {
	    return empService.partialUpdateSalary(id, salary);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public String deleteById(@PathVariable int id) {
		empService.deleteById(id);
		return "Employee deleted with id: " + id;
	}
	@DeleteMapping("/deleteAll")
	public String deleteAll() {
		empService.deleteAll();
		return "All Employee Deleted";
	}
	@GetMapping("/salaryGreaterThan/{salary}")
	public List<Employee> findBySalaryGreaterThan(@PathVariable long salary){
		return empService.findBySalaryGreaterThan(salary);
	}
	@GetMapping("/salaryLowerThan/{salary}")
	public List<Employee> findBySalaryLessThan(@PathVariable long salary){
		return empService.findBySalaryLessThan(salary);
	}
	@GetMapping("/salaryBetween/{min}/{max}")
	public List<Employee> findBySalaryBetween(@PathVariable long min,@PathVariable long max){
		return empService.findBySalaryBetween(min,max);
	}
	@PatchMapping("/set-dept/{id}/{deptId}")
	public Employee updateDept(@PathVariable int id,@PathVariable int deptId) {
		return empService.updateDept(id,deptId); 
	}
			

}
