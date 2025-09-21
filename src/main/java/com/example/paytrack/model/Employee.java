package com.example.paytrack.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {
    @Id
     private Long employeeId;
 private String employeeName;
 private int age;
 private Long mobile;

 @OneToOne(mappedBy="employee",cascade=CascadeType.ALL)
 @JsonManagedReference
 private Payroll payroll;
 public Employee(){

 }
  public Employee(Long employeeId, String employeeNmae, int age, Long
 mobile, Payroll payroll) {
 this.employeeId = employeeId;
 this.employeeName = employeeName;
 this.age = age;
 this.mobile = mobile;
 this.payroll = payroll;
 }
  public Long getEmployeeId() {
    return employeeId;
  }
  public void setEmployeeId(Long employeeId) {
    this.employeeId = employeeId;
  }
  public String getEmployeeName() {
    return employeeName;
  }
  public void setEmployeeName(String employeeName) {
    this.employeeName = employeeName;
  }
  public int getAge() {
    return age;
  }
  public void setAge(int age) {
    this.age = age;
  }
  public Long getMobile() {
    return mobile;
  }
  public void setMobile(Long mobile) {
    this.mobile = mobile;
  }
  public Payroll getPayroll() {
    return payroll;
  }
  public void setPayroll(Payroll payroll) {
    this.payroll = payroll;
  }



    
}
