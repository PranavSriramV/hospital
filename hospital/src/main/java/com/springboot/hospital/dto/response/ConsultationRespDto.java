package com.springboot.hospital.dto.response;

import com.springboot.hospital.enums.ConsultStatus;

import java.time.Instant;
import java.time.LocalDate;

public record ConsultationRespDto(
        long id,
        long appointmentId,
        String diagnosis,
        String treatmentPlan,
        double bmi,
        LocalDate followUpDate,
        ConsultStatus consultStatus,
        Instant consultDate
) {
}
