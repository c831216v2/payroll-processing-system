package com.clayton.payroll_processing_system;


import com.clayton.payroll_processing_system.entity.PayrollRecord;
import com.clayton.payroll_processing_system.util.PayslipGenerator;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import com.clayton.payroll_processing_system.repository.PayrollRecordRepository;
import com.clayton.payroll_processing_system.repository.EmployeeRepository;

import java.util.List;

@Component
public class PayslipTasklet implements Tasklet {

    @Autowired
    private PayrollRecordRepository payrollRecordRepository;

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        List<PayrollRecord> records = payrollRecordRepository.findAll();
        for (PayrollRecord record : records) {
            // Step 5: Generate payslip for each record
            System.out.println("Generating payslip for Employee: " + record.getEmployeeId());

            PayslipGenerator.generatePdf(record);


        }
        return RepeatStatus.FINISHED;
    }
}
