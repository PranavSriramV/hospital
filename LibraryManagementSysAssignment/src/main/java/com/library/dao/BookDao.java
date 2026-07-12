package com.library.dao;

import com.library.enums.BookStatus;
import com.library.enums.Genre;
import com.library.model.Book;

import java.util.List;

public interface BookDao {

    Book save(Book book);

    Book findById(int id);

    List<Book> findAll();

    Book update(Book book);

    void delete(int id);

    List<Book> findBooksByAuthor(int authorId);

    List<Book> findBooksBorrowedByMember(int memberId);

    List<Book> filterBooks(Genre genre, BookStatus status);

}


