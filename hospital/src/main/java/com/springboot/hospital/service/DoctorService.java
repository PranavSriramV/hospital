package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.DoctorReqDto;
import com.springboot.hospital.dto.response.DoctorRespDto;
import com.springboot.hospital.dto.response.DoctorStatDto;
import com.springboot.hospital.enums.Role;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.DoctorMapper;
import com.springboot.hospital.mapper.UserMapper;
import com.springboot.hospital.model.Department;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.model.User;
import com.springboot.hospital.repository.AppointmentRepository;
import com.springboot.hospital.repository.DepartmentRepository;
import com.springboot.hospital.repository.DoctorRepository;
import com.springboot.hospital.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void insert(long departmentId, DoctorReqDto doctorReqDto) {
        // Step 1: Fetch Department from given departmentId
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department id invalid."));

        // Step 2: Fetch User details from dto and save it in DB
        User user = UserMapper.convertDtoToEntity(
                doctorReqDto.username(),
                doctorReqDto.email(),
                doctorReqDto.password(),
                Role.DOCTOR);
        // encode password before saving in db
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setActivated(true);
        user = userRepository.save(user); // this user reference has an id attached.

        // Step 3: Map doctorReqDto to Doctor entity
        Doctor doctor = DoctorMapper.convertDtoToEntity(doctorReqDto);

        // Step 4: Attach user and department to this doctor
        doctor.setUser(user);
        doctor.setDepartment(department);

        // Step 5: Save doctor in DB
        doctorRepository.save(doctor);
    }

    public List<DoctorRespDto> getByDepartmentId(long departmentId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Doctor> list = doctorRepository.findByDepartmentId(departmentId, pageable);

        return list
                .stream()
                .map(DoctorMapper::convertEntityToDto)
                .toList();
    }

    public List<DoctorRespDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Doctor> list = doctorRepository.fetchAll(pageable).getContent();

        return list
                .stream()
                .map(DoctorMapper::convertEntityToDto)
                .toList();
    }

    public DoctorRespDto getById(long id) {
        Doctor doctor = doctorRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor id Invalid"));

        return DoctorMapper.convertEntityToDto(doctor);
    }

    public List<DoctorStatDto> getAppointmentCountForEachDoctor() {
        return appointmentRepository.getAppointmentCountForEachDoctor();
    }

    @Transactional
    public void deactivateDoctor(String doctorUsername) {
        // Step 1: Fetch Doctor from repository using doctorUsername
        Doctor doctor = doctorRepository.getDoctorByUsername(doctorUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor username invalid"));

        // Step 2: Update the isActive flag and save it back in DB
        doctor.setActive(false);
        doctor.getUser().setActivated(false);
        doctorRepository.save(doctor);
    }
}
