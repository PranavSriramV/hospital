package com.springboot.hospital.dto.request;

import com.springboot.hospital.enums.Gender;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record PatientDto(
        @NotBlank(message = "Full name cannot be blank")
        String fullName,
        LocalDate dateOfBirth,
        Gender gender,
        String mobileNumber,
        String email,
        String bloodGroup,
        double height,
        double weight,
        String address,
        String emergencyContact,
        String allergies,
        String medicalHistory,
        String insuranceProvider,
        String insuranceNumber,
        String username,
        String password
) {
}
