package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.PatientDto;
import com.springboot.hospital.dto.response.PatientRespDto;
import com.springboot.hospital.model.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    public static Patient mapDtoToEntity(PatientDto patientDto) {
        Patient patient = new Patient();
        patient.setFullName(patientDto.fullName());
        patient.setDateOfBirth(patientDto.dateOfBirth());
        patient.setGender(patientDto.gender());
        patient.setMobileNumber(patientDto.mobileNumber());
        patient.setEmail(patientDto.email());
        patient.setBloodGroup(patientDto.bloodGroup());
        patient.setHeight(patientDto.height());
        patient.setWeight(patientDto.weight());
        patient.setAddress(patientDto.address());
        patient.setEmergencyContact(patientDto.emergencyContact());
        patient.setAllergies(patientDto.allergies());
        patient.setMedicalHistory(patientDto.medicalHistory());
        patient.setInsuranceProvider(patientDto.insuranceProvider());
        patient.setInsuranceNumber(patientDto.insuranceNumber());
        return patient;
    }

    public static PatientRespDto mapEntityToDto(Patient patient) {
        return new PatientRespDto(
                patient.getId(),
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getMobileNumber(),
                patient.getEmail(),
                patient.getBloodGroup()
        );
    }
}
