package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.DepartmentDto;
import com.springboot.hospital.dto.response.DepartmentRespDto;
import com.springboot.hospital.model.Department;
import com.springboot.hospital.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DepartmentController {

    private final DepartmentService departmentService;

    /**
     Body: {
     "departmentName" : "Cardiology",
     "description" : "Heart related care"
     }
     */
    @PostMapping("/add")
    public void add(@Valid @RequestBody DepartmentDto departmentDto) {
        departmentService.add(departmentDto);
    }

    @GetMapping("/get-all")
    public List<DepartmentRespDto> getAll() {
        return departmentService.getAll();
    }

    @GetMapping("/get-one/{id}")
    public DepartmentRespDto getById(@PathVariable long id) {
        return departmentService.getById(id);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id,
                       @Valid @RequestBody DepartmentDto departmentDto) {
        departmentService.update(id, departmentDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        departmentService.delete(id);
    }
}
