package com.fullstack.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.fullstack.model.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, Integer>{
	//custom methods
	Employee findByEmpEmailIdAndEmpPassword(String empEmailId,String empPassword);
}
