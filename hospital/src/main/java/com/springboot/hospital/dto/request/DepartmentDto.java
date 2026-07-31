package com.springboot.hospital.dto.request;

import jakarta.validation.constraints.NotBlank;

public record DepartmentDto(
        @NotBlank(message = "Department name cannot be blank")
        String departmentName,
        String description
) {
}
