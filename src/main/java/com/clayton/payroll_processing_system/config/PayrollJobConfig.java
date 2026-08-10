package com.clayton.payroll_processing_system.config;

import com.clayton.payroll_processing_system.entity.Employee;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
import com.clayton.payroll_processing_system.processor.PayrollProcessor;
import com.clayton.payroll_processing_system.repository.EmployeeRepository;
import com.clayton.payroll_processing_system.repository.PayrollRecordRepository;
import com.clayton.payroll_processing_system.PayslipTasklet;
import com.clayton.payroll_processing_system.PayslipTasklet;
import com.clayton.payroll_processing_system.processor.PayrollProcessor;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;


@Configuration
public class PayrollJobConfig {

    // 🔹 Autowired Tasklets
    @Autowired
    private PayslipTasklet payslipTasklet;

    //@Autowired
    //private EmailReportTasklet emailReportTasklet;

    // 🔹 Step 1: Payroll processing step
    @Bean
    public Step payrollStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            FlatFileItemReader<Employee> employeeReader,

            com.clayton.payroll_processing_system.processor.PayrollProcessor payrollProcessor,
            //payroll_processing_system.processor.PayrollProcessor payrollProcessor,
            JpaItemWriter<PayrollRecord> payrollWriter) {

        return new StepBuilder("payrollStep", jobRepository)
                .<Employee, PayrollRecord>chunk(10, transactionManager)
                .reader(employeeReader)
                .processor(payrollProcessor)
                .writer(payrollWriter)
                .build();
    }

    // 🔹 Step 2: Payslip generation step
    @Bean
    public Step payslipStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("payslipStep", jobRepository)
                .tasklet(payslipTasklet, transactionManager)
                .build();
    }

    // 🔹 Step 3: Email reporting step
    @Bean
    public Step emailStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        Tasklet emailReportTasklet = null;
        return new StepBuilder("emailStep", jobRepository)
                .tasklet(emailReportTasklet, transactionManager)
                .build();
    }

    // 🔹 Job definition: run steps in sequence
    @Bean
    public Job payrollJob(JobRepository jobRepository,
                          Step payrollStep,
                          Step payslipStep,
                          Step emailStep) {

        return new JobBuilder("payrollJob", jobRepository)
                .start(payrollStep)
                .next(payslipStep)
                .next(emailStep)
                .build();
    }
}
