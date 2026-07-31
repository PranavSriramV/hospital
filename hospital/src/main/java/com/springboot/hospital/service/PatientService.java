package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.PatientDto;
import com.springboot.hospital.dto.response.PatientRespDto;
import com.springboot.hospital.enums.Role;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.PatientMapper;
import com.springboot.hospital.mapper.UserMapper;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.model.User;
import com.springboot.hospital.repository.PatientRepository;
import com.springboot.hospital.repository.UserRepository;
import jakarta.validation.Valid;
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
public class PatientService {
    private final PatientMapper patientMapper;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Transactional
    public Patient add(PatientDto patientDto) {
        // Fetch User entity from dto
        User user = UserMapper.convertDtoToEntity(patientDto.username(), patientDto.email(), patientDto.password(), Role.PATIENT);
        // encode the password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // save user in db
        user = userRepository.save(user);

        // Convert dto to Entity
        Patient patient = PatientMapper.mapDtoToEntity(patientDto);

        // Attach user to patient
        patient.setUser(user);

        // Give this dto to patient repository and save it in Db
        return patientRepository.save(patient);
    }

    public List<PatientRespDto> getAll(int page, int size) {
        if (size == 0)
            throw new RuntimeException("Size has to be more than 0");
        // Work with Pagination
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "registrationDate"));
        // Fetch all patient info
        List<Patient> list = patientRepository.fetchAll(pageable).getContent();

        // Convert List<Patient> to List<PatientRespDto>
        return list
                .stream()
                .map(PatientMapper::mapEntityToDto)
                .toList();
    }

    public PatientRespDto getById(long id) {
        // If id is found, we return Dto
        Patient patient = patientRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient id Invalid"));

        return PatientMapper.mapEntityToDto(patient);
    }

    public void delete(long id) {
        // Validate this id, to check if it exists
        Patient patient = patientRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient id Invalid"));

        // In soft delete, we flip the isActive boolean from true to false
        patient.setActive(false);

        // Now save it in Db
        patientRepository.save(patient); // this becomes an edit op since id of this patient is present
    }

    public void update(long id, @Valid PatientDto patientDto) {
        // Validate this id, to check if it exists
        Patient patientDB = patientRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient id Invalid"));

        // Replace the fields of patientDB [old] with patientDto [New]
        patientDB.setFullName(patientDto.fullName());
        patientDB.setMobileNumber(patientDto.mobileNumber());
        patientDB.setAddress(patientDto.address());
        patientDB.setAllergies(patientDto.allergies());
        patientDB.setMedicalHistory(patientDto.medicalHistory());
        patientDB.setInsuranceProvider(patientDto.insuranceProvider());
        patientDB.setInsuranceNumber(patientDto.insuranceNumber());

        // Re-save it in DB
        patientRepository.save(patientDB);
    }
}
