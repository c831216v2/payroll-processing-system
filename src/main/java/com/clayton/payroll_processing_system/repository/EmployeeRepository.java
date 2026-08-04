package com.clayton.payroll_processing_system.repository;

import com.clayton.payroll_processing_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
}