package com.fullstack.service;

import com.fullstack.model.Employee;
import com.fullstack.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl {

    @Autowired
    private EmployeeRepository employeeRepository;

    // SIGN UP
    public Employee signUp(Employee employee) {
        return employeeRepository.save(employee);
    }

    // SIGN IN
    public boolean signIn(String empEmailId, String empPassword) {
        Employee employee =
                employeeRepository.findByEmpEmailIdAndEmpPassword(empEmailId, empPassword);

        return employee != null;
    }
}
