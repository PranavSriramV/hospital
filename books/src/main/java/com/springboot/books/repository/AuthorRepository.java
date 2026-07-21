package com.springboot.books.repository;

import com.springboot.books.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    Author findByUserUsername(String authorUsername);

}
