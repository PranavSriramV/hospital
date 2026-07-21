package com.springboot.books.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookReqDto(
        @NotBlank(message = "Field is mandatory")
        String title,
        @NotBlank(message = "Field is mandatory")
        String isbn,
        @NotNull(message = "Field is mandatory")
        @Min(value = 1000, message = "Publication year is invalid")
        int publicationYear

) {
}
