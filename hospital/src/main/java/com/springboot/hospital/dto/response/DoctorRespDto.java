package com.springboot.hospital.dto.response;

import java.time.LocalTime;

public record DoctorRespDto(
        long id,
        String name,
        String specialty,
        String qualification,
        String designation,
        double consultationFee,
        String hospitalName,
        String availableDays,
        LocalTime availableFrom,
        LocalTime availableTo,
        String departmentName,
        String imageUrl
) {
}
