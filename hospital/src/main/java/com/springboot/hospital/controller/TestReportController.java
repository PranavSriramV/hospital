package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.TestReportReqDto;
import com.springboot.hospital.dto.response.TestReportRespDto;
import com.springboot.hospital.service.TestReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test-report")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class TestReportController {

    private final TestReportService testReportService;

    @PostMapping("/add/{consultationId}")
    public void insert(@PathVariable long consultationId,
                       @Valid @RequestBody TestReportReqDto dto) {
        testReportService.insert(consultationId, dto);
    }

    @GetMapping("/by-consultation/{consultationId}")
    public List<TestReportRespDto> getByConsultationId(@PathVariable long consultationId) {
        return testReportService.getByConsultationId(consultationId);
    }
}
