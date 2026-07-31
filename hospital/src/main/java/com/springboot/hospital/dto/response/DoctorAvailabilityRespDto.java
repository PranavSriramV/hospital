package com.springboot.hospital.dto.response;

import com.springboot.hospital.enums.SlotStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public record DoctorAvailabilityRespDto(
        long id,
        LocalDate availableDate,
        LocalTime startTime,
        LocalTime endTime,
        SlotStatus slotStatus
) {
}
