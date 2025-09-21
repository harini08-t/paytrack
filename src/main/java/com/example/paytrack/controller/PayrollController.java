package com.example.paytrack.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.paytrack.model.Payroll;
import com.example.paytrack.service.PayrollService;

@RestController
public class PayrollController {

    private PayrollService ps;

    public PayrollController(PayrollService ps) {
        this.ps = ps;
    }

    @PostMapping("/employee/{employeeId}/payroll")
    public ResponseEntity<Payroll> postPayroll(@PathVariable Long employeeId,
            @RequestBody Payroll payroll) {

        Payroll obj = ps.postPayroll(employeeId, payroll);

        return new ResponseEntity<Payroll>(obj, HttpStatus.CREATED);
    }

    @GetMapping("employee/{employeeId}/payroll")
    public ResponseEntity<Payroll> getPayroll(@PathVariable Long employeeId) {
        Payroll pay = ps.getPayroll(employeeId);
        return new ResponseEntity<Payroll>(pay, HttpStatus.OK);
    }

}
