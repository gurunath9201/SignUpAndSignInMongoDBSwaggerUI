package com.fullstack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fullstack.model.Employee;
import com.fullstack.service.EmployeeServiceImpl;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	@Autowired
	private EmployeeServiceImpl employeeService;
	
	@PostMapping("/signup")
	public ResponseEntity<Employee> signUp(@RequestBody Employee employee)
	{
		return ResponseEntity.ok(employeeService.signUp(employee));
	}
	
	@GetMapping("/signin/{empEmailId}/{empPassword}")
	public ResponseEntity<Boolean> signIn(@PathVariable String empEmailId, @PathVariable String empPassword)
	{
		return ResponseEntity.ok(employeeService.signIn(empEmailId, empPassword));
	}
}
