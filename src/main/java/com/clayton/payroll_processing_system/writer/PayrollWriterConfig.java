package com.clayton.payroll_processing_system.writer;

import com.clayton.payroll_processing_system.entity.PayrollRecord;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PayrollWriterConfig {

    @Bean
    public JpaItemWriter<PayrollRecord> payrollWriter(
            EntityManagerFactory entityManagerFactory) {

        JpaItemWriter<PayrollRecord> writer =
                new JpaItemWriter<>();

        writer.setEntityManagerFactory(entityManagerFactory);

        return writer;
    }
}