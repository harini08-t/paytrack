package com.example.paytrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.paytrack.model.Employee;
import com.example.paytrack.repository.EmployeeRepo;

@Service
public class EmployeeService {

    private EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public Employee postEmployee(Employee obj) {
        return employeeRepo.save(obj);
    }

    public List<Employee> getEmployees() {
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(Long employeeId) {
        return employeeRepo.findById(employeeId).orElse(null);
    }

}
