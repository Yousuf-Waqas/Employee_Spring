package com.jsp.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int dept_id;
	
	@NotBlank(message = "Location is required")
	private String location;
	@NotBlank(message = "Pincode is required")
	@Size(min=3,max=12,message = "pincodes must be between 3 to 12 characters")
	@Pattern(regexp = "^[0-9]{3,12}$", message = "Pincode must contain only digits")
	private String pincode;
	@NotBlank(message = "Department is required")
	private String deptName;
	
	@OneToMany(mappedBy="dept")
	@JsonManagedReference
	private List<Employee> employees;
	public List<Employee> getEmployees(){
		return employees;
	}
	public void setEmployees(List<Employee> employees) {
		this.employees=employees;
	}
	
	
	public int getDept_id() {
		return dept_id;
	}
	public void setDept_id(int dept_id) {
		this.dept_id = dept_id;
	}
	
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	
	

}
