package com.springboot.books.dto.response;

public record BookResDto(
        long id,
        String title,
        String isbn,
        int publicationYear,
        String authorName
) {
}
