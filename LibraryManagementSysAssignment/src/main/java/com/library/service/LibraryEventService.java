package com.library.service;

import com.library.dao.LibraryEventDao;
import com.library.dao.impl.LibraryEventDaoImpl;
import com.library.enums.EventType;
import com.library.model.LibraryEvent;

import java.time.Instant;
import java.util.List;

public class LibraryEventService {

    private final LibraryEventDao libraryEventDao = new LibraryEventDaoImpl();

    public LibraryEvent save(LibraryEvent event) {
        return libraryEventDao.save(event);
    }

    public LibraryEvent findById(int id) {
        return libraryEventDao.findById(id);
    }

    public List<LibraryEvent> findAll() {
        return libraryEventDao.findAll();
    }

    public void delete(int id) {
        libraryEventDao.delete(id);
    }

    public LibraryEvent update(LibraryEvent event, String title, Instant eventDate, String eventType) {
        event.setTitle(title);
        event.setEventDate(eventDate);
        event.setEventType(EventType.valueOf(eventType));
        return libraryEventDao.update(event);
    }

}
