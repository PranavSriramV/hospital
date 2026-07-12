package com.library.controller;

import com.library.model.LibraryEvent;
import com.library.service.LibraryEventService;

import java.time.Instant;
import java.util.List;

public class LibraryEventController {

    private final LibraryEventService libraryEventService = new LibraryEventService();

    public LibraryEvent save(LibraryEvent event) {
        return libraryEventService.save(event);
    }

    public LibraryEvent findById(int id) {
        return libraryEventService.findById(id);
    }

    public List<LibraryEvent> findAll() {
        return libraryEventService.findAll();
    }

    public void delete(int id) {
        libraryEventService.delete(id);
    }

    public LibraryEvent update(LibraryEvent event, String title, Instant eventDate, String eventType) {
        return libraryEventService.update(event, title, eventDate, eventType);
    }

}
