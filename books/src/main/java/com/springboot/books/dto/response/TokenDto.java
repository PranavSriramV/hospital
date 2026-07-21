package com.springboot.books.dto.response;

public record TokenDto(
        String token,
        String expiration,
        String role
) {
}
