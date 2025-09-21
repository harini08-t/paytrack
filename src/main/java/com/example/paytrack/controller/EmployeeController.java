package com.example.paytrack.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.paytrack.model.Employee;
import com.example.paytrack.service.EmployeeService;

@RestController
public class EmployeeController {

    private EmployeeService es;

    public EmployeeController(EmployeeService es) {
        this.es = es;
    }

    @PostMapping("/employee")
    public ResponseEntity<Employee> postEmployee(@RequestBody Employee obj) {
        Employee eobj = es.postEmployee(obj);
        return new ResponseEntity<Employee>(eobj, HttpStatus.CREATED);
    }

    @GetMapping("/employee")
    public ResponseEntity<List<Employee>> getEmployees() {

        List<Employee> lobj = es.getEmployees();
        return new ResponseEntity<List<Employee>>(lobj, HttpStatus.OK);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long employeeId) {
        Employee obj = es.getEmployeeById(employeeId);
        return new ResponseEntity<Employee>(obj, HttpStatus.OK);

    }

}
