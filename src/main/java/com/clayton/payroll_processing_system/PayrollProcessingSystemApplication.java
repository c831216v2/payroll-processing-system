package com.clayton.payroll_processing_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.clayton.payroll_processing_system.entity.Employee;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
import com.clayton.payroll_processing_system.processor.PayrollProcessor;

@SpringBootApplication
public class PayrollProcessingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayrollProcessingSystemApplication.class, args);
	}
}
