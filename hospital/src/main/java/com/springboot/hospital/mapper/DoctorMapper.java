package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.DoctorReqDto;
import com.springboot.hospital.dto.response.DoctorRespDto;
import com.springboot.hospital.model.Doctor;
import org.springframework.stereotype.Component;

@Component
public class DoctorMapper {

    public static Doctor convertDtoToEntity(DoctorReqDto doctorReqDto) {
        Doctor doctor = new Doctor();
        doctor.setName(doctorReqDto.name());
        doctor.setSpecialty(doctorReqDto.specialty());
        doctor.setQualification(doctorReqDto.qualification());
        doctor.setExperience(doctorReqDto.experience());
        doctor.setDesignation(doctorReqDto.designation());
        doctor.setLicenseNumber(doctorReqDto.licenseNumber());
        doctor.setConsultationFee(doctorReqDto.consultationFee());
        doctor.setHospitalName(doctorReqDto.hospitalName());
        doctor.setAvailableDays(doctorReqDto.availableDays());
        doctor.setAvailableFrom(doctorReqDto.availableFrom());
        doctor.setAvailableTo(doctorReqDto.availableTo());
        doctor.setEmail(doctorReqDto.email());
        doctor.setMobileNumber(doctorReqDto.mobileNumber());
        return doctor;
    }

    public static DoctorRespDto convertEntityToDto(Doctor doctor) {
        return new DoctorRespDto(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialty(),
                doctor.getQualification(),
                doctor.getDesignation(),
                doctor.getConsultationFee(),
                doctor.getHospitalName(),
                doctor.getAvailableDays(),
                doctor.getAvailableFrom(),
                doctor.getAvailableTo(),
                doctor.getDepartment().getDepartmentName(),
                doctor.getImageUrl()
        );
    }
}
