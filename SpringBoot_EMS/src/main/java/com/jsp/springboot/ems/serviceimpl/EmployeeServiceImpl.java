package com.jsp.springboot.ems.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springboot.ems.entity.Employee;
import com.jsp.springboot.ems.exception.EmployeeNotFoundByIdException;
import com.jsp.springboot.ems.repository.EmployeeRepository;
import com.jsp.springboot.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> findAllEmployee() {
        List<Employee> employees = repository.findAll();
        if (employees.isEmpty()) {
            throw new EmployeeNotFoundByIdException("No employee records found.");
        }
        return employees;
    }

    @Override
    public Employee findByEmployeeId(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundByIdException("Employee not found with ID: " + id));
    }

    @Override
    public Employee updateById(int id, Employee updatedEmployee) {
        Employee existing = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundByIdException("Cannot update. Employee not found with ID: " + id));

        updatedEmployee.setId(existing.getId()); // Ensure the ID is preserved
        return repository.save(updatedEmployee);
    }

   

	

	@Override
	public Employee deleteEmployeeById(int id) {
		// TODO Auto-generated method stub
				Employee employee = repository.findById(id)
		                .orElseThrow(() -> new EmployeeNotFoundByIdException("Cannot delete. Employee not found with ID: " + id));

		        repository.delete(employee);
		        return employee;
				
	}
	@Override
	public List<Employee> fetchByTitle(String title) {
		List<Employee> employees=repository.findByTitle(title);
		
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundByIdException("No employees found by the title ");
		}else {
		return employees;
		}
}
}