package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.ConsultationReqDto;
import com.springboot.hospital.dto.response.ConsultationRespDto;
import com.springboot.hospital.enums.ConsultStatus;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.ConsultationMapper;
import com.springboot.hospital.model.Appointment;
import com.springboot.hospital.model.Consultation;
import com.springboot.hospital.repository.AppointmentRepository;
import com.springboot.hospital.repository.ConsultationRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultationService {
    private final ConsultationRepository consultationRepository;
    private final AppointmentRepository appointmentRepository;

    public void insert(long appointmentId, @Valid ConsultationReqDto dto) {
        // Step 1: Fetch Appointment using given appointmentId
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment id invalid"));

        // Step 2: Map dto to entity, this also calculates BMI
        Consultation consultation = ConsultationMapper.convertDtoToEntity(dto);

        // Step 3: Attach appointment to consultation
        consultation.setAppointment(appointment);

        // Step 4: Save consultation in DB
        consultationRepository.save(consultation);
    }

    public ConsultationRespDto getByAppointmentId(long appointmentId) {
        Consultation consultation = consultationRepository.getByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found for this appointment"));

        return ConsultationMapper.convertEntityToDto(consultation);
    }

    public void markComplete(long id) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation id Invalid"));

        consultation.setConsultStatus(ConsultStatus.COMPLETED);

        consultationRepository.save(consultation);
    }
}
