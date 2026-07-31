package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.DoctorAvailabilityReqDto;
import com.springboot.hospital.dto.response.DoctorAvailabilityRespDto;
import com.springboot.hospital.enums.SlotStatus;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.DoctorAvailabilityMapper;
import com.springboot.hospital.model.Doctor;
import com.springboot.hospital.model.DoctorAvailability;
import com.springboot.hospital.repository.DoctorAvailabilityRepository;
import com.springboot.hospital.repository.DoctorRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorAvailabilityService {
    private final DoctorAvailabilityRepository doctorAvailabilityRepository;
    private final DoctorRepository doctorRepository;

    public void insert(long doctorId, @Valid DoctorAvailabilityReqDto dto) {
        // Step 1: Fetch Doctor using given doctorId
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor id invalid"));

        // Step 2: Map dto to entity
        DoctorAvailability availability = DoctorAvailabilityMapper.convertDtoToEntity(dto);

        // Step 3: Attach doctor to availability
        availability.setDoctor(doctor);

        // Step 4: Save availability in DB
        doctorAvailabilityRepository.save(availability);
    }

    public List<DoctorAvailabilityRespDto> getAvailableSlotsByDoctorId(long doctorId) {
        List<DoctorAvailability> list = doctorAvailabilityRepository
                .getByDoctorIdAndStatus(doctorId, SlotStatus.AVAILABLE);

        return list
                .stream()
                .map(DoctorAvailabilityMapper::convertEntityToDto)
                .toList();
    }
}
