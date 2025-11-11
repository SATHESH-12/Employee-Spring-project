package com.jsp.springboot.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springboot.ems.entity.Employee;
import com.jsp.springboot.ems.service.EmployeeService;
import com.jsp.springboot.ems.utility.ResponseStructure;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public ResponseEntity<ResponseStructure<Employee>> addEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = service.addEmployee(employee);

        ResponseStructure<Employee> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Employee object created successfully");
        rs.setData(savedEmployee);

        return new ResponseEntity<>(rs, HttpStatus.CREATED);
    }


//	@GetMapping
//	// @RequestMapping(value="/find-all",method=RequestMethod.GET)
//	public List<Employee> findAllEmployees() {
//		return service.findAllEmployee();
//	}
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Employee>>> findAllEmployee() {
        List<Employee> employees = service.findAllEmployee();

        ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Employee list retrieved successfully");
        rs.setData(employees);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }


    @GetMapping("/id")
    public ResponseEntity<ResponseStructure<Employee>> findByEmployeeId(int id) {
        Employee employee = service.findByEmployeeId(id);

        ResponseStructure<Employee> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Employee retrieved successfully");
        rs.setData(employee);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Employee>> updateByEmployeeId(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        Employee updated = service.updateById(id, updatedEmployee);

        ResponseStructure<Employee> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Employee updated successfully");
        rs.setData(updated);

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }

    @DeleteMapping("/id")
    public ResponseEntity<ResponseStructure<Employee>> deleteById(int id) {
        Employee deletedEmployee = service.deleteEmployeeById(id);

        ResponseStructure<Employee> responseStructure = new ResponseStructure<>();
        responseStructure.setStatusCode(HttpStatus.OK.value());
        responseStructure.setMessage("Employee deleted successfully");
        responseStructure.setData(deletedEmployee);

        return new ResponseEntity<>(responseStructure, HttpStatus.OK);
    }
    @GetMapping("/title/{title}")
	public ResponseEntity<ResponseStructure<List<Employee>>> fetchByTitle(@PathVariable String title){
		List<Employee> employees=service.fetchByTitle(title);
		ResponseStructure<List<Employee>> rs=new ResponseStructure<List<Employee>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Employee objects found ssuccessfully");
		rs.setData(employees);
		
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs,HttpStatus.FOUND);
	}

}
