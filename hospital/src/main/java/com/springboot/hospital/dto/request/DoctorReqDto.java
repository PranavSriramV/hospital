package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalTime;

public record DoctorReqDto(
        @NotBlank(message = "Name is mandatory")
        String name,
        @NotBlank(message = "Specialty is mandatory")
        String specialty,
        String qualification,
        String experience,
        String designation,
        @NotBlank(message = "License number is mandatory")
        String licenseNumber,
        double consultationFee,
        String hospitalName,
        String availableDays,
        LocalTime availableFrom,
        LocalTime availableTo,
        String email,
        String mobileNumber,
        String username,
        String password
) {
}
