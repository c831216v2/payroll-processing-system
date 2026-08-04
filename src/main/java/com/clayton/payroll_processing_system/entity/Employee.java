package com.clayton.payroll_processing_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Employee {

    @Id
    private String employeeId;

    private String firstName;
    private String lastName;
    private String department;
    private Double salary;
}