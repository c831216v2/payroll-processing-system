package com.clayton.payroll_processing_system;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Component  // 🔹 Makes this discoverable as a Spring bean
public class EmailReportTasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        // For now, just log to console
        System.out.println("Sending payroll summary email...");

        // Later you can add real email logic here
        // e.g., using JavaMailSender or Spring Mail

        return RepeatStatus.FINISHED;
    }
}
