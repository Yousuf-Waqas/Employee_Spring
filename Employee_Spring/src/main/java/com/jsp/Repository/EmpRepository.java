package com.jsp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Integer>{
	List<Employee> findAllByOrderByIdAsc();
//	List<Employee> findByName(String name);//it is case sensitive 
	//to ignore cases we use query to bypass the cases
	//either we could've use findByNameIgnoreCase(name) in controller and service 
	//or we could just use ignore case directly in the repository to bypass cases
	//we have to pass the whole name to find the user
	@Query("SELECT e FROM Employee e WHERE LOWER(e.name) = LOWER(:name)")
	List<Employee> findByName(@Param("name") String name);
	//finding salary greater than given amount
	List<Employee> findBySalaryGreaterThan(long salary);
	//finding salary lower than given amount
	List<Employee> findBySalaryLessThan(long salary);
	//finding salary between the range
	List<Employee> findBySalaryBetween(long min, long max);
	
	
}
