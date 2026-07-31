package com.springboot.hospital.repository;

import com.springboot.hospital.model.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestReportRepository extends JpaRepository<TestReport, Long> {
    List<TestReport> findByConsultationId(long consultationId);
}
