package com.springboot.hospital.controller;

import com.springboot.hospital.dto.request.DoctorReqDto;
import com.springboot.hospital.dto.response.DoctorRespDto;
import com.springboot.hospital.dto.response.DoctorStatDto;
import com.springboot.hospital.dto.response.UploadDto;
import com.springboot.hospital.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

    private final DoctorService doctorService;

    /*
    Body:
    {
        name : "",
        specialty : "",
        qualification: "",
        licenseNumber: "",
        consultationFee: 500,
        username : "",
        password: ""
    }
    * */
    @PostMapping("/add/{departmentId}")
    public void insert(@PathVariable long departmentId,
                       @Valid @RequestBody DoctorReqDto doctorReqDto) {
        doctorService.insert(departmentId, doctorReqDto);
    }

    @GetMapping("/by-department/{departmentId}")
    public List<DoctorRespDto> getByDepartmentId(@PathVariable long departmentId,
                                                 @RequestParam(required = false, defaultValue = "0") int page,
                                                 @RequestParam(required = false, defaultValue = "50") int size) {
        return doctorService.getByDepartmentId(departmentId, page, size);
    }

    @GetMapping("/get-all")
    public List<DoctorRespDto> getAll(@RequestParam(required = false, defaultValue = "0") int page,
                                      @RequestParam(required = false, defaultValue = "50") int size) {
        return doctorService.getAll(page, size);
    }

    @GetMapping("/get-one/{id}")
    public DoctorRespDto getById(@PathVariable long id) {
        return doctorService.getById(id);
    }

    @GetMapping("/count/appointments-for-each-doctor")
    public List<DoctorStatDto> getAppointmentCountForEachDoctor() {
        return doctorService.getAppointmentCountForEachDoctor();
    }

    @DeleteMapping("/de-activate")
    public void deactivateDoctor(Principal principal) {
        String doctorUsername = principal.getName();
        doctorService.deactivateDoctor(doctorUsername);
    }
    @PostMapping("/image/upload/{doctorId}")
    public UploadDto uploadImage(@PathVariable long doctorId,
                                 @RequestParam("pImage") MultipartFile imageFile) throws IOException, InterruptedException {
        return doctorService.uploadImage(doctorId, imageFile);
    }
}
