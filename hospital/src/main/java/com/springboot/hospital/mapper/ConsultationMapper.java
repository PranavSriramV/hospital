package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.ConsultationReqDto;
import com.springboot.hospital.dto.response.ConsultationRespDto;
import com.springboot.hospital.model.Consultation;
import org.springframework.stereotype.Component;

@Component
public class ConsultationMapper {

    public static Consultation convertDtoToEntity(ConsultationReqDto dto) {
        Consultation consultation = new Consultation();
        consultation.setCurrentSymptoms(dto.currentSymptoms());
        consultation.setPhysicalExam(dto.physicalExam());
        consultation.setDiagnosis(dto.diagnosis());
        consultation.setBloodPressure(dto.bloodPressure());
        consultation.setPulseRate(dto.pulseRate());
        consultation.setTemperature(dto.temperature());
        consultation.setHeight(dto.height());
        consultation.setWeight(dto.weight());
        consultation.setTreatmentPlan(dto.treatmentPlan());
        consultation.setRecommendedTest(dto.recommendedTest());
        consultation.setDoctorNotes(dto.doctorNotes());
        consultation.setFollowUpDate(dto.followUpDate());

        // Calculate BMI = weight(kg) / (height(m) * height(m))
        if (dto.height() > 0) {
            double heightInMeters = dto.height() / 100;
            double bmi = dto.weight() / (heightInMeters * heightInMeters);
            consultation.setBmi(bmi);
        }
        return consultation;
    }

    public static ConsultationRespDto convertEntityToDto(Consultation consultation) {
        return new ConsultationRespDto(
                consultation.getId(),
                consultation.getAppointment().getId(),
                consultation.getDiagnosis(),
                consultation.getTreatmentPlan(),
                consultation.getBmi(),
                consultation.getFollowUpDate(),
                consultation.getConsultStatus(),
                consultation.getConsultDate()
        );
    }
}
