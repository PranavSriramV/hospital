package com.springboot.books.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;

    @Column(nullable = false, unique = true)
    private String isbn;

    private int publicationYear;

    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
}
