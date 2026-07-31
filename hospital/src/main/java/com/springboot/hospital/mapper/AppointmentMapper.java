package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.AppointmentReqDto;
import com.springboot.hospital.dto.response.AppointmentRespDto;
import com.springboot.hospital.model.Appointment;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    public static Appointment convertDtoToEntity(AppointmentReqDto dto) {
        Appointment appointment = new Appointment();
        appointment.setPreferredDate(dto.preferredDate());
        appointment.setPreferredTime(dto.preferredTime());
        appointment.setAppointmentType(dto.appointmentType());
        appointment.setNatureOfVisit(dto.natureOfVisit());
        appointment.setSymptomsDescription(dto.symptomsDescription());
        return appointment;
    }

    public static AppointmentRespDto convertEntityToDto(Appointment appointment) {
        return new AppointmentRespDto(
                appointment.getId(),
                appointment.getPatient().getFullName(),
                appointment.getDoctor().getName(),
                appointment.getBookingDate(),
                appointment.getPreferredDate(),
                appointment.getPreferredTime(),
                appointment.getAppointmentType(),
                appointment.getTokenNumber(),
                appointment.getRoomNumber(),
                appointment.getStatus()
        );
    }
}
