package com.library.service;

import com.library.dao.AuthorDao;
import com.library.dao.impl.AuthorDaoImpl;
import com.library.model.Author;

import java.util.List;

public class AuthorService {

    private final AuthorDao authorDao = new AuthorDaoImpl();

    public Author save(Author author) {
        return authorDao.save(author);
    }

    public Author findById(int id) {
        return authorDao.findById(id);
    }

    public List<Author> findAll() {
        return authorDao.findAll();
    }

    public void delete(int id) {
        authorDao.delete(id);
    }

    public Author update(Author author, String name, String country) {
        author.setName(name);
        author.setCountry(country);
        return authorDao.update(author);
    }

}
