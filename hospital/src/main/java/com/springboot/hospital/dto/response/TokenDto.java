package com.springboot.hospital.dto.response;

public record TokenDto(
        String token,
        String expiration,
        String role
) {
}
