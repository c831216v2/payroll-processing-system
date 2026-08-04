package com.clayton.payroll_processing_system.processor;

import com.clayton.payroll_processing_system.entity.Employee;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PayrollProcessor
        implements ItemProcessor<Employee, PayrollRecord> {

    @Override
    public PayrollRecord process(Employee employee) {

        double grossSalary = employee.getSalary();

        double tax = grossSalary * 0.18;
        double pension = grossSalary * 0.07;
        double medicalAid = grossSalary * 0.05;

        double netSalary =
                grossSalary - tax - pension - medicalAid;

        PayrollRecord record =
                new PayrollRecord();

        record.setEmployeeId(employee.getEmployeeId());
        record.setGrossSalary(grossSalary);
        record.setTax(tax);
        record.setPension(pension);
        record.setMedicalAid(medicalAid);
        record.setNetSalary(netSalary);
        record.setProcessedDate(LocalDate.now());

        if (employee.getEmployeeId() == null ||
                employee.getEmployeeId().isBlank()) {
            throw new IllegalArgumentException(
                    "Employee ID is required");
        }

        if (employee.getSalary() == null ||
                employee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid salary");
        }

        System.out.println(
                "Processed Employee: "
                        + employee.getEmployeeId()
                        + " | Net Salary: "
                        + netSalary
        );

        System.out.println("Reading employee: "
                + employee.getEmployeeId());

        return record;
    }
}