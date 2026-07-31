package com.springboot.hospital.dto.response;

import com.springboot.hospital.enums.PaymentStatus;

import java.time.Instant;

public record PaymentRespDto(
        long id,
        long appointmentId,
        double amount,
        String paymentMode,
        String transactionId,
        Instant paymentDate,
        PaymentStatus paymentStatus
) {
}
