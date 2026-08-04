package com.clayton.payroll_processing_system.repository;

import com.clayton.payroll_processing_system.entity.PayrollRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PayrollRecordRepository extends JpaRepository<PayrollRecord, Long> {
}