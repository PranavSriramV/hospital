package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.AppointmentReqDto;
import com.springboot.hospital.dto.response.AppointmentRespDto;
import com.springboot.hospital.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/appointment")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {

    private final AppointmentService appointmentService;

    /*
    Body:
    {
        preferredDate : "2026-08-01",
        preferredTime : "10:30:00",
        appointmentType : "IN_PERSON",
        natureOfVisit : "New Consultation",
        symptomsDescription : "Fever and cough"
    }
    * */
    @PostMapping("/book/{doctorId}")
    public void book(Principal principal,
                     @PathVariable long doctorId,
                     @RequestParam(required = false) Long availabilityId,
                     @Valid @RequestBody AppointmentReqDto appointmentReqDto) {
        String patientUsername = principal.getName();
        appointmentService.book(patientUsername, doctorId, availabilityId, appointmentReqDto);
    }

    @GetMapping("/my-appointments")
    public List<AppointmentRespDto> getByPatientUsername(Principal principal,
                                                          @RequestParam(required = false, defaultValue = "0") int page,
                                                          @RequestParam(required = false, defaultValue = "20") int size) {
        String patientUsername = principal.getName();
        return appointmentService.getByPatientUsername(patientUsername, page, size);
    }

    @GetMapping("/doctor-schedule")
    public List<AppointmentRespDto> getByDoctorUsername(Principal principal,
                                                        @RequestParam(required = false, defaultValue = "0") int page,
                                                        @RequestParam(required = false, defaultValue = "20") int size) {
        String doctorUsername = principal.getName();
        return appointmentService.getByDoctorUsername(doctorUsername, page, size);
    }

    @PutMapping("/cancel/{id}")
    public void cancel(@PathVariable long id, @RequestParam String cancellationReason) {
        appointmentService.cancel(id, cancellationReason);
    }

    @PutMapping("/confirm/{id}")
    public void confirm(@PathVariable long id) {
        appointmentService.confirm(id);
    }

    @PutMapping("/complete/{id}")
    public void complete(@PathVariable long id, @RequestParam(required = false) String remarks) {
        appointmentService.complete(id, remarks);
    }
}
