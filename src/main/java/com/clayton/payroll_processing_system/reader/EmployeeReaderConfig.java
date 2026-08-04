package com.clayton.payroll_processing_system.reader;

import com.clayton.payroll_processing_system.entity.Employee;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeReaderConfig {

    @Bean
    public FlatFileItemReader<Employee> employeeReader() {

        FlatFileItemReader<Employee> reader =
                new FlatFileItemReader<>();

        reader.setResource(
                new ClassPathResource("data/employees.csv"));

        reader.setLinesToSkip(1);

        DefaultLineMapper<Employee> lineMapper =
                new DefaultLineMapper<>();

        DelimitedLineTokenizer tokenizer =
                new DelimitedLineTokenizer();

        tokenizer.setNames(
                "employeeId",
                "firstName",
                "lastName",
                "department",
                "salary"
        );

        BeanWrapperFieldSetMapper<Employee> fieldSetMapper =
                new BeanWrapperFieldSetMapper<>();

        fieldSetMapper.setTargetType(Employee.class);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        reader.setLineMapper(lineMapper);

        return reader;
    }
}
