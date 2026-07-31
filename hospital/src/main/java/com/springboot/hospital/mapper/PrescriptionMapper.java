package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.PrescriptionReqDto;
import com.springboot.hospital.dto.response.PrescriptionRespDto;
import com.springboot.hospital.model.Prescription;
import org.springframework.stereotype.Component;

@Component
public class PrescriptionMapper {

    public static Prescription convertDtoToEntity(PrescriptionReqDto dto) {
        Prescription prescription = new Prescription();
        prescription.setMedicineName(dto.medicineName());
        prescription.setDosage(dto.dosage());
        prescription.setFrequency(dto.frequency());
        prescription.setDuration(dto.duration());
        prescription.setInstructions(dto.instructions());
        return prescription;
    }

    public static PrescriptionRespDto convertEntityToDto(Prescription prescription) {
        return new PrescriptionRespDto(
                prescription.getId(),
                prescription.getMedicineName(),
                prescription.getDosage(),
                prescription.getFrequency(),
                prescription.getDuration(),
                prescription.getInstructions()
        );
    }
}
