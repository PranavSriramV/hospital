package com.springboot.books.repository;

import com.springboot.books.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book,Long> {
    @Query("""
            select b
            from Book b
            where b.isbn = ?1 AND b.isActive = true
            """)
    Optional<Book> fetchByIsbn(String isbn);

    @Query("""
            select b
            from Book b
            where b.isActive = true
            """)
    Page<Book> fetchAll(Pageable pageable);

    boolean existsByIsbn(String isbn);

    // now this repository all has all JpaRepository methods
    /*
    - save
    - findAll
    - findById
    - deleteById
    * */
}
