package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.DoctorAvailabilityReqDto;
import com.springboot.hospital.dto.response.DoctorAvailabilityRespDto;
import com.springboot.hospital.service.DoctorAvailabilityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorAvailabilityController {

    private final DoctorAvailabilityService doctorAvailabilityService;

    @PostMapping("/add/{doctorId}")
    public void insert(@PathVariable long doctorId,
                       @Valid @RequestBody DoctorAvailabilityReqDto dto) {
        doctorAvailabilityService.insert(doctorId, dto);
    }

    @GetMapping("/by-doctor/{doctorId}")
    public List<DoctorAvailabilityRespDto> getAvailableSlotsByDoctorId(@PathVariable long doctorId) {
        return doctorAvailabilityService.getAvailableSlotsByDoctorId(doctorId);
    }
}
