package com.example.paytrack.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Payroll {

    @Id
    private Long payrollId;
    private double amount;
    private int noOfDaysWorked;
    @OneToOne
    @JsonBackReference
    private Employee employee;

    public Payroll(){

    }

    public Payroll(Long payrollId, double amount, int noOfDaysWorked, Employee employee) {
        this.payrollId = payrollId;
        this.amount = amount;
        this.noOfDaysWorked = noOfDaysWorked;
        this.employee = employee;
    }

    public Long getPayrollId() {
        return payrollId;
    }

    public void setPayrollId(Long payrollId) {
        this.payrollId = payrollId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getNoOfDaysWorked() {
        return noOfDaysWorked;
    }

    public void setNoOfDaysWorked(int noOfDaysWorked) {
        this.noOfDaysWorked = noOfDaysWorked;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    
     
    
       
}
