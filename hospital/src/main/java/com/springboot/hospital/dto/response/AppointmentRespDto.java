package com.springboot.hospital.dto.response;

import com.springboot.hospital.enums.AppointmentStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentRespDto(
        long id,
        String patientName,
        String doctorName,
        Instant bookingDate,
        LocalDate preferredDate,
        LocalTime preferredTime,
        String appointmentType,
        int tokenNumber,
        String roomNumber,
        AppointmentStatus status
) {
}
