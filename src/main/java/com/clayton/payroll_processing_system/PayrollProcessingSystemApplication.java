package com.clayton.payroll_processing_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.clayton.payroll_processing_system.entity.Employee;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
import com.clayton.payroll_processing_system.processor.PayrollProcessor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PayrollProcessingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayrollProcessingSystemApplication.class, args);
	}

	@Bean
	CommandLineRunner testPayroll(PayrollProcessor processor) {
		return args -> {

			Employee employee = new Employee();

			employee.setEmployeeId("EMP001");
			employee.setSalary(50000.0);

			PayrollRecord result = processor.process(employee);

			System.out.println("Tax: " + result.getTax());
			System.out.println("Pension: " + result.getPension());
			System.out.println("Medical Aid: " + result.getMedicalAid());
			System.out.println("Net Salary: " + result.getNetSalary());

		};
	}

}
