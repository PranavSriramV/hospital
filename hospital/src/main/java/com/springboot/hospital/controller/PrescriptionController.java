package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.PrescriptionReqDto;
import com.springboot.hospital.dto.response.PrescriptionRespDto;
import com.springboot.hospital.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescription")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping("/add/{consultationId}")
    public void insert(@PathVariable long consultationId,
                       @Valid @RequestBody PrescriptionReqDto dto) {
        prescriptionService.insert(consultationId, dto);
    }

    @GetMapping("/by-consultation/{consultationId}")
    public List<PrescriptionRespDto> getByConsultationId(@PathVariable long consultationId) {
        return prescriptionService.getByConsultationId(consultationId);
    }
}
