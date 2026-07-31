package com.springboot.hospital.dto.response;

import java.time.Instant;

public record TestReportRespDto(
        long id,
        String testName,
        String result,
        String reportFile,
        Instant reportDate
) {
}
