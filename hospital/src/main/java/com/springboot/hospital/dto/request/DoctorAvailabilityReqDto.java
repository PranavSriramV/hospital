package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record DoctorAvailabilityReqDto(
        @NotNull(message = "Available date is mandatory")
        LocalDate availableDate,
        @NotNull(message = "Start time is mandatory")
        LocalTime startTime,
        @NotNull(message = "End time is mandatory")
        LocalTime endTime
) {
}
