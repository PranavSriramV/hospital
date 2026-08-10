package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.ConsultationReqDto;
import com.springboot.hospital.dto.response.ConsultationRespDto;
import com.springboot.hospital.service.ConsultationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultation")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping("/add/{appointmentId}")
    public void insert(@PathVariable long appointmentId,
                       @Valid @RequestBody ConsultationReqDto dto) {
        consultationService.insert(appointmentId, dto);
    }

    @GetMapping("/by-appointment/{appointmentId}")
    public ConsultationRespDto getByAppointmentId(@PathVariable long appointmentId) {
        return consultationService.getByAppointmentId(appointmentId);
    }

    @PutMapping("/mark-complete/{id}")
    public void markComplete(@PathVariable long id) {
        consultationService.markComplete(id);
    }
}
