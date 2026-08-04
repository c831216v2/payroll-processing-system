package com.clayton.payroll_processing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class PayrollRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private Double grossSalary;
    private Double tax;
    private Double pension;
    private Double medicalAid;
    private Double netSalary;
    private LocalDate processedDate;
}