
package com.employee.management.controller;

import com.employee.management.model.Employee;
import com.employee.management.repository.EmployeeRepository;

public class EmployeeRegistration {

    private EmployeeRepository employeeRepository;

    public EmployeeRegistration(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void registerEmployee(Employee employee) {
        employeeRepository.save(employee);
        System.out.println("Employee registered successfully!");
    }
}

