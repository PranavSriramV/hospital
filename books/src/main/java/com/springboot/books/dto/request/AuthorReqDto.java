package com.springboot.books.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AuthorReqDto(
        @NotBlank(message = "Name cannot be blank")
        @Size(min = 3, message = "Name should be minimum 3 chars")
        @Pattern(regexp = "[a-zA-Z ]+" , message = "Only chars and space are allowed in name")
        String name,
        @NotBlank(message = "Username is mandatory")
        String username,
        @NotBlank(message = "password is mandatory")
        @Size(min = 5, max = 15, message = "Password should've min 5 and max 15 chars")
        String password
){

}
