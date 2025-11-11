package com.jsp.springboot.ems.service;

import java.util.List;

import com.jsp.springboot.ems.entity.Employee;

public interface EmployeeService {
	Employee addEmployee(Employee employee);
	List<Employee> findAllEmployee();
	
	Employee findByEmployeeId(int id);
	
	Employee updateById(int id, Employee updatedEmployee);
	
	Employee deleteEmployeeById(int id);
	
	List<Employee> fetchByTitle(String title);
	

}
