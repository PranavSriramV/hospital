package com.springboot.hospital.mapper;

import com.springboot.hospital.dto.request.DoctorAvailabilityReqDto;
import com.springboot.hospital.dto.response.DoctorAvailabilityRespDto;
import com.springboot.hospital.model.DoctorAvailability;
import org.springframework.stereotype.Component;

@Component
public class DoctorAvailabilityMapper {

    public static DoctorAvailability convertDtoToEntity(DoctorAvailabilityReqDto dto) {
        DoctorAvailability availability = new DoctorAvailability();
        availability.setAvailableDate(dto.availableDate());
        availability.setStartTime(dto.startTime());
        availability.setEndTime(dto.endTime());
        return availability;
    }

    public static DoctorAvailabilityRespDto convertEntityToDto(DoctorAvailability availability) {
        return new DoctorAvailabilityRespDto(
                availability.getId(),
                availability.getAvailableDate(),
                availability.getStartTime(),
                availability.getEndTime(),
                availability.getSlotStatus()
        );
    }
}
