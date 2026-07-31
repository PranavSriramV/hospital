package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotBlank;

public record PrescriptionReqDto(
        @NotBlank(message = "Medicine name is mandatory")
        String medicineName,
        String dosage,
        String frequency,
        String duration,
        String instructions
) {
}
