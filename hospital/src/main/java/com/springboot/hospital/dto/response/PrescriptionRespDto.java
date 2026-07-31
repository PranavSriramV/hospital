package com.springboot.hospital.dto.response;

public record PrescriptionRespDto(
        long id,
        String medicineName,
        String dosage,
        String frequency,
        String duration,
        String instructions
) {
}
