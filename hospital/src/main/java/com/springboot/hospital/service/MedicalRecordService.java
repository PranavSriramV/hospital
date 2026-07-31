package com.springboot.hospital.service;

import com.springboot.hospital.exception.ResourceNotFoundException;
import com.springboot.hospital.model.Consultation;
import com.springboot.hospital.model.MedicalRecord;
import com.springboot.hospital.model.Patient;
import com.springboot.hospital.repository.ConsultationRepository;
import com.springboot.hospital.repository.MedicalRecordRepository;
import com.springboot.hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final ConsultationRepository consultationRepository;

    public void insert(long patientId, long consultationId, String prescriptionSummary) {
        // Step 1: Fetch Patient using given patientId
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient id invalid"));

        // Step 2: Fetch Consultation using given consultationId
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation id invalid"));

        // Step 3: Build the medical record from the consultation details
        MedicalRecord record = new MedicalRecord();
        record.setPatient(patient);
        record.setConsultation(consultation);
        record.setDiagnosis(consultation.getDiagnosis());
        record.setTreatment(consultation.getTreatmentPlan());
        record.setPrescriptionSummary(prescriptionSummary);

        // Step 4: Save medical record in DB
        medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> getByPatientId(long patientId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return medicalRecordRepository.findByPatientId(patientId, pageable);
    }
}
