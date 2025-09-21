package com.example.paytrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.paytrack.model.Payroll;

@Repository
public interface PayrollRepo extends JpaRepository<Payroll, Long>{

    
}
