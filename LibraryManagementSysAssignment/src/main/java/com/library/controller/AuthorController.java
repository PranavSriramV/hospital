package com.library.controller;

import com.library.model.Author;
import com.library.service.AuthorService;

import java.util.List;

public class AuthorController {

    private final AuthorService authorService = new AuthorService();

    public Author save(Author author) {
        return authorService.save(author);
    }

    public Author findById(int id) {
        return authorService.findById(id);
    }

    public List<Author> findAll() {
        return authorService.findAll();
    }

    public void delete(int id) {
        authorService.delete(id);
    }

    public Author update(Author author, String name, String country) {
        return authorService.update(author, name, country);
    }

}