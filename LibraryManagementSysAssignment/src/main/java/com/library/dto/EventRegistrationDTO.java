package com.library.dto;

import com.library.enums.AttendanceStatus;

import java.time.LocalDate;

public record EventRegistrationDTO(
        int registrationId,
        int memberId,
        String memberName,
        int eventId,
        String eventTitle,
        LocalDate registeredDate,
        AttendanceStatus attendanceStatus
) {
}