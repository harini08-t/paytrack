package com.example.paytrack.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.paytrack.model.Payroll;
import com.example.paytrack.repository.PayrollRepo;

@Service
public class PayrollService {

    private PayrollRepo payrollRepo;

    public PayrollService(PayrollRepo payrollRepo) {
        this.payrollRepo = payrollRepo;
    }

    private Map<Long, Payroll> map = new HashMap<>();

    public Payroll postPayroll(Long employeeId, Payroll payroll) {
        map.put(employeeId, payroll);
        return payroll;
    }

    public Payroll getPayroll(Long employeeId) {
        return payrollRepo.findById(employeeId).orElse(null);
    }

}
