package com.library.controller;

import com.library.enums.BookStatus;
import com.library.enums.Genre;
import com.library.model.Book;
import com.library.service.BookService;

import java.util.List;

public class BookController {

    private final BookService bookService = new BookService();

    public Book save(Book book) {
        return bookService.save(book);
    }

    public Book findById(int id) {
        return bookService.findById(id);
    }

    public List<Book> findAll() {
        return bookService.findAll();
    }

    public void delete(int id) {
        bookService.delete(id);
    }

    public Book update(Book book, String title, String genre, String status, int publishedYear) {
        return bookService.update(book, title, genre, status, publishedYear);
    }

    public List<Book> findBooksByAuthor(int authorId) {
        return bookService.findBooksByAuthor(authorId);
    }

    public List<Book> findBooksBorrowedByMember(int memberId) {
        return bookService.findBooksBorrowedByMember(memberId);
    }

    public List<Book> filterBooks(Genre genre, BookStatus status) {
        return bookService.filterBooks(genre, status);
    }

}
