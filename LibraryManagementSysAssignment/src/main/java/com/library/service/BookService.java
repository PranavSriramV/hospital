package com.library.service;

import com.library.dao.BookDao;
import com.library.dao.impl.BookDaoImpl;
import com.library.enums.BookStatus;
import com.library.enums.Genre;
import com.library.model.Book;

import java.util.List;

public class BookService {

    private final BookDao bookDao = new BookDaoImpl();

    public Book save(Book book) {
        return bookDao.save(book);
    }

    public Book findById(int id) {
        return bookDao.findById(id);
    }

    public List<Book> findAll() {
        return bookDao.findAll();
    }

    public void delete(int id) {
        bookDao.delete(id);
    }

    public Book update(Book book, String title, String genre, String status, int publishedYear) {
        book.setTitle(title);
        book.setGenre(Genre.valueOf(genre));
        book.setStatus(BookStatus.valueOf(status));
        book.setPublishedYear(publishedYear);
        return bookDao.update(book);
    }

    public List<Book> findBooksByAuthor(int authorId) {
        return bookDao.findBooksByAuthor(authorId);
    }

    public List<Book> findBooksBorrowedByMember(int memberId) {
        return bookDao.findBooksBorrowedByMember(memberId);
    }

    public List<Book> filterBooks(Genre genre, BookStatus status) {
        return bookDao.filterBooks(genre, status);
    }

}