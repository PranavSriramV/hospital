package com.library.dao;

import com.library.model.Author;

import java.util.List;

public interface AuthorDao {

    Author save(Author author);

    Author findById(int id);

    List<Author> findAll();

    Author update(Author author);

    void delete(int id);

}
