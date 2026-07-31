package com.springboot.hospital.dto.request;

import java.time.LocalDate;

public record ConsultationReqDto(
        String currentSymptoms,
        String physicalExam,
        String diagnosis,
        String bloodPressure,
        String pulseRate,
        String temperature,
        double height,
        double weight,
        String treatmentPlan,
        String recommendedTest,
        String doctorNotes,
        LocalDate followUpDate
) {
}
