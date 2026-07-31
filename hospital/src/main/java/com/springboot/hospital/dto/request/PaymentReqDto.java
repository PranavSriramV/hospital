package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PaymentReqDto(
        @Min(value = 1, message = "Amount should be more than 0")
        double amount,
        @NotBlank(message = "Payment mode is mandatory")
        String paymentMode,
        @NotBlank(message = "Transaction id is mandatory")
        String transactionId
) {
}
