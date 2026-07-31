package com.springboot.hospital.dto.response;

import com.springboot.hospital.enums.Gender;

import java.time.LocalDate;

public record PatientRespDto(
        long id,
        String fullName,
        LocalDate dateOfBirth,
        Gender gender,
        String mobileNumber,
        String email,
        String bloodGroup
) {
}
