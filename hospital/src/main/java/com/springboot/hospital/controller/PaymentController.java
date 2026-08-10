package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.PaymentReqDto;
import com.springboot.hospital.dto.response.PaymentRespDto;
import com.springboot.hospital.enums.PaymentStatus;
import com.springboot.hospital.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/add/{appointmentId}")
    public void insert(@PathVariable long appointmentId,
                       @Valid @RequestBody PaymentReqDto dto) {
        paymentService.insert(appointmentId, dto);
    }

    @GetMapping("/by-appointment/{appointmentId}")
    public List<PaymentRespDto> getByAppointmentId(@PathVariable long appointmentId) {
        return paymentService.getByAppointmentId(appointmentId);
    }

    @PutMapping("/mark-status/{transactionId}")
    public void markStatus(@PathVariable String transactionId, @RequestParam PaymentStatus status) {
        paymentService.markStatus(transactionId, status);
    }
}
