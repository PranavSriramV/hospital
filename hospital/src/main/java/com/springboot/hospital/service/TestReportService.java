package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.TestReportReqDto;
import com.springboot.hospital.dto.response.TestReportRespDto;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.TestReportMapper;
import com.springboot.hospital.model.Consultation;
import com.springboot.hospital.model.TestReport;
import com.springboot.hospital.repository.ConsultationRepository;
import com.springboot.hospital.repository.TestReportRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestReportService {
    private final TestReportRepository testReportRepository;
    private final ConsultationRepository consultationRepository;

    public void insert(long consultationId, @Valid TestReportReqDto dto) {
        // Step 1: Fetch Consultation using given consultationId
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation id invalid"));

        // Step 2: Map dto to entity
        TestReport testReport = TestReportMapper.convertDtoToEntity(dto);

        // Step 3: Attach consultation to test report
        testReport.setConsultation(consultation);

        // Step 4: Save test report in DB
        testReportRepository.save(testReport);
    }

    public List<TestReportRespDto> getByConsultationId(long consultationId) {
        List<TestReport> list = testReportRepository.findByConsultationId(consultationId);

        return list
                .stream()
                .map(TestReportMapper::convertEntityToDto)
                .toList();
    }
}
