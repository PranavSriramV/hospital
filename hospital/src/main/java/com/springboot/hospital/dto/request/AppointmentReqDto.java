package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentReqDto(
        @NotNull(message = "Preferred date is mandatory")
        LocalDate preferredDate,
        @NotNull(message = "Preferred time is mandatory")
        LocalTime preferredTime,
        @NotBlank(message = "Appointment type is mandatory")
        String appointmentType,
        String natureOfVisit,
        String symptomsDescription
) {
}
