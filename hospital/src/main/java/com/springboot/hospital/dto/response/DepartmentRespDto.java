package com.springboot.hospital.dto.response;

public record DepartmentRespDto(
        long id,
        String departmentName,
        String description
) {
}
