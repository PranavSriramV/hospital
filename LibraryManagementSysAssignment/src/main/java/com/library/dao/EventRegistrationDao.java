package com.library.dao;

import com.library.model.EventRegistration;
import com.library.model.Member;

import java.util.List;

public interface EventRegistrationDao {

    EventRegistration save(EventRegistration registration);

    EventRegistration findById(int id);

    List<EventRegistration> findAll();

    EventRegistration update(EventRegistration registration);

    void delete(int id);

    List<EventRegistration> findRegistrationsForEvent(int eventId);

    List<Member> findNoShowsForEvent(int eventId);

}