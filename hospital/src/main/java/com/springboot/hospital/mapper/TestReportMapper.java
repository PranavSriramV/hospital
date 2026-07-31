package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.TestReportReqDto;
import com.springboot.hospital.dto.response.TestReportRespDto;
import com.springboot.hospital.model.TestReport;
import org.springframework.stereotype.Component;

@Component
public class TestReportMapper {

    public static TestReport convertDtoToEntity(TestReportReqDto dto) {
        TestReport testReport = new TestReport();
        testReport.setTestName(dto.testName());
        testReport.setResult(dto.result());
        testReport.setReportFile(dto.reportFile());
        return testReport;
    }

    public static TestReportRespDto convertEntityToDto(TestReport testReport) {
        return new TestReportRespDto(
                testReport.getId(),
                testReport.getTestName(),
                testReport.getResult(),
                testReport.getReportFile(),
                testReport.getReportDate()
        );
    }
}
