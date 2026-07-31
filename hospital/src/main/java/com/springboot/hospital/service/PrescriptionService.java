package com.springboot.hospital.service;

import com.springboot.hospital.dto.request.PrescriptionReqDto;
import com.springboot.hospital.dto.response.PrescriptionRespDto;
import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.mapper.PrescriptionMapper;
import com.springboot.hospital.model.Consultation;
import com.springboot.hospital.model.Prescription;
import com.springboot.hospital.repository.ConsultationRepository;
import com.springboot.hospital.repository.PrescriptionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final ConsultationRepository consultationRepository;

    public void insert(long consultationId, @Valid PrescriptionReqDto dto) {
        // Step 1: Fetch Consultation using given consultationId
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation id invalid"));

        // Step 2: Map dto to entity
        Prescription prescription = PrescriptionMapper.convertDtoToEntity(dto);

        // Step 3: Attach consultation to prescription
        prescription.setConsultation(consultation);

        // Step 4: Save prescription in DB
        prescriptionRepository.save(prescription);
    }

    public List<PrescriptionRespDto> getByConsultationId(long consultationId) {
        List<Prescription> list = prescriptionRepository.findByConsultationId(consultationId);

        return list
                .stream()
                .map(PrescriptionMapper::convertEntityToDto)
                .toList();
    }
}
