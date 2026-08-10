package com.springboot.hospital.controller;

import com.springboot.hospital.model.MedicalRecord;
import com.springboot.hospital.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-record")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @PostMapping("/add/{patientId}/{consultationId}")
    public void insert(@PathVariable long patientId,
                       @PathVariable long consultationId,
                       @RequestParam(required = false) String prescriptionSummary) {
        medicalRecordService.insert(patientId, consultationId, prescriptionSummary);
    }

    @GetMapping("/by-patient/{patientId}")
    public List<MedicalRecord> getByPatientId(@PathVariable long patientId,
                                              @RequestParam(required = false, defaultValue = "0") int page,
                                              @RequestParam(required = false, defaultValue = "20") int size) {
        return medicalRecordService.getByPatientId(patientId, page, size);
    }
}
