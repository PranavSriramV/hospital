package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.PatientDto;
import com.springboot.hospital.dto.response.PatientRespDto;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    private final PatientService patientService;

    /**
     Body: {
     "fullName" : "Harry Potter",
     "dateOfBirth" : "1990-07-31",
     "gender" : "MALE",
     "mobileNumber" : "9999999999",
     "email" : "harry@hogwarts.com",
     "username" : "harryp",
     "password" : "password123"
     }
     */
    @PostMapping("/add")
    public Patient add(@Valid @RequestBody PatientDto patientDto) {
        return patientService.add(patientDto);
    }

    @GetMapping("/get-all")
    public List<PatientRespDto> getAll(@RequestParam(required = false, defaultValue = "0") Integer page,
                                       @RequestParam(required = false, defaultValue = "20") Integer size) {
        return patientService.getAll(page, size);
    }

    @GetMapping("/get-one/{id}")
    public PatientRespDto getById(@PathVariable long id) {
        return patientService.getById(id);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id,
                       @Valid @RequestBody PatientDto patientDto) {
        patientService.update(id, patientDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        patientService.delete(id);
    }
}
