package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TestReportReqDto(
        @NotBlank(message = "Test name is mandatory")
        String testName,
        String result,
        String reportFile
) {
}
