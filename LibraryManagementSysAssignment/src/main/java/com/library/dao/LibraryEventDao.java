package com.library.dao;

import com.library.model.LibraryEvent;

import java.util.List;

public interface LibraryEventDao {

    LibraryEvent save(LibraryEvent event);

    LibraryEvent findById(int id);

    List<LibraryEvent> findAll();

    LibraryEvent update(LibraryEvent event);

    void delete(int id);

}
