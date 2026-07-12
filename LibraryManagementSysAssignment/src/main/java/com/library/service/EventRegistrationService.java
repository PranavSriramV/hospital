package com.library.service;

import com.library.dao.EventRegistrationDao;
import com.library.dao.impl.EventRegistrationDaoImpl;
import com.library.dto.EventRegistrationDTO;
import com.library.enums.AttendanceStatus;
import com.library.mapper.EventRegistrationMapper;
import com.library.model.EventRegistration;
import com.library.model.Member;

import java.util.ArrayList;
import java.util.List;

public class EventRegistrationService {

    private final EventRegistrationDao eventRegistrationDao = new EventRegistrationDaoImpl();
    private final EventRegistrationMapper mapper = new EventRegistrationMapper();

    public EventRegistration save(EventRegistration registration) {
        return eventRegistrationDao.save(registration);
    }

    public EventRegistration findById(int id) {
        return eventRegistrationDao.findById(id);
    }

    public List<EventRegistration> findAll() {
        return eventRegistrationDao.findAll();
    }

    public void delete(int id) {
        eventRegistrationDao.delete(id);
    }

    public EventRegistration update(EventRegistration registration, String attendanceStatus) {
        registration.setAttendanceStatus(AttendanceStatus.valueOf(attendanceStatus));
        return eventRegistrationDao.update(registration);
    }

    public List<EventRegistrationDTO> findRegistrationsForEvent(int eventId) {
        List<EventRegistration> list = eventRegistrationDao.findRegistrationsForEvent(eventId);
        List<EventRegistrationDTO> dtoList = new ArrayList<>();

        for(EventRegistration registration : list)
            dtoList.add(mapper.mapEntityToDto(registration));

        return dtoList;
    }

    public List<Member> findNoShowsForEvent(int eventId) {
        return eventRegistrationDao.findNoShowsForEvent(eventId);
    }

}