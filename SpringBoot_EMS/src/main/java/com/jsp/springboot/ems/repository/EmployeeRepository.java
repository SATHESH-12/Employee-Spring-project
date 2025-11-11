package com.jsp.springboot.ems.repository;



import java.util.List;
import java.util.Optional;

import org.hibernate.query.NativeQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jsp.springboot.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	//JPQL
	@Query("FROM Employee e WHERE e.title=?1")
	List<Employee> fetchByEmployeeTitle(String title);
	
	//SQL
	@Query(value = "SELECT * FROM employee WHERE salary BETWEEN ?1 AND ?2", nativeQuery = true)
	List<Employee> fetchBySalaryBetween(int salary1, int salary2);
	
	//findBy
//	Optional<Employee>findByEmail(String email);
//	List<Employee>findByDes(String des);
//	List<Employee>findBySalaryGreaterThan(int salary);
//	List<Employee>findBySalaryLessThan(int salary);
//	List<Employee>findByTitleLike(String salary);
//    //deleteBy
//	List<Employee>deleteByTitle(String title);
//	Optional<Employee>deleteByEmail(String email);
//	List<Employee>deleteByDes(String des);
//	List<Employee>deleteBySalaryBetween(int salary);
//    List<Employee>deleteBySalaryGreaterThan(int salary);
//	List<Employee>deleteBySalaryLessThan(int salary);
//	List<Employee>deleteByTitleLike(String salary);

	List<Employee> findByTitle(String title);
	

}