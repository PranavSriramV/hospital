package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.DepartmentDto;
import com.springboot.hospital.dto.response.DepartmentRespDto;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.DepartmentMapper;
import com.springboot.hospital.model.Department;
import com.springboot.hospital.repository.DepartmentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public Department add(DepartmentDto departmentDto) {
        Department department = DepartmentMapper.mapDtoToEntity(departmentDto);
        return departmentRepository.save(department);
    }

    public List<DepartmentRespDto> getAll() {
        List<Department> list = departmentRepository.findAll();

        return list
                .stream()
                .map(DepartmentMapper::mapEntityToDto)
                .toList();
    }

    public DepartmentRespDto getById(long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department id Invalid"));

        return DepartmentMapper.mapEntityToDto(department);
    }

    public void update(long id, @Valid DepartmentDto departmentDto) {
        Department departmentDB = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department id Invalid"));

        departmentDB.setDepartmentName(departmentDto.departmentName());
        departmentDB.setDescription(departmentDto.description());

        departmentRepository.save(departmentDB);
    }

    public void delete(long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department id Invalid"));

        departmentRepository.deleteById(id);
    }
}
