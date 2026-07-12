package com.library.controller;

import com.library.dto.EventRegistrationDTO;
import com.library.model.EventRegistration;
import com.library.model.Member;
import com.library.service.EventRegistrationService;

import java.util.List;

public class EventRegistrationController {

    private final EventRegistrationService eventRegistrationService = new EventRegistrationService();

    public EventRegistration save(EventRegistration registration) {
        return eventRegistrationService.save(registration);
    }

    public EventRegistration findById(int id) {
        return eventRegistrationService.findById(id);
    }

    public List<EventRegistration> findAll() {
        return eventRegistrationService.findAll();
    }

    public void delete(int id) {
        eventRegistrationService.delete(id);
    }

    public EventRegistration update(EventRegistration registration, String attendanceStatus) {
        return eventRegistrationService.update(registration, attendanceStatus);
    }

    public List<EventRegistrationDTO> findRegistrationsForEvent(int eventId) {
        return eventRegistrationService.findRegistrationsForEvent(eventId);
    }

    public List<Member> findNoShowsForEvent(int eventId) {
        return eventRegistrationService.findNoShowsForEvent(eventId);
    }

}