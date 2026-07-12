package com.library.mapper;

import com.library.dto.EventRegistrationDTO;
import com.library.model.EventRegistration;

import java.time.LocalDate;

public class EventRegistrationMapper {

    public EventRegistrationDTO mapEntityToDto(EventRegistration registration) {

        EventRegistrationDTO dto = new EventRegistrationDTO(
                registration.getId(),
                registration.getMember().getId(),
                registration.getMember().getName(),
                registration.getEvent().getId(),
                registration.getEvent().getTitle(),
                LocalDate.parse(registration.getRegisteredAt().toString().split("T")[0]),
                registration.getAttendanceStatus()
        );

        return dto;
    }

}
