package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.DepartmentDto;
import com.springboot.hospital.dto.response.DepartmentRespDto;
import com.springboot.hospital.model.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public static Department mapDtoToEntity(DepartmentDto departmentDto) {
        Department department = new Department();
        department.setDepartmentName(departmentDto.departmentName());
        department.setDescription(departmentDto.description());
        return department;
    }

    public static DepartmentRespDto mapEntityToDto(Department department) {
        return new DepartmentRespDto(
                department.getId(),
                department.getDepartmentName(),
                department.getDescription()
        );
    }
}
