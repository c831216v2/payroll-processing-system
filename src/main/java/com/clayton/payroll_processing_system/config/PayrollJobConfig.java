package com.clayton.payroll_processing_system.config;

import com.clayton.payroll_processing_system.entity.Employee;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PayrollJobConfig {

    @Bean
    public Step payrollStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            FlatFileItemReader<Employee> employeeReader,
            com.clayton.payroll_processing_system.processor.PayrollProcessor payrollProcessor,
            JpaItemWriter<PayrollRecord> payrollWriter) {

        return new StepBuilder("payrollStep", jobRepository)
                .<Employee, PayrollRecord>chunk(10, transactionManager)
                .reader(employeeReader)
                .processor(payrollProcessor)
                .writer(payrollWriter)
                .build();
    }

    @Bean
    public Job payrollJob(
            JobRepository jobRepository,
            Step payrollStep) {

        return new JobBuilder("payrollJob", jobRepository)
                .start(payrollStep)
                .build();
    }
}