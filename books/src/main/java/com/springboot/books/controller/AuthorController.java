package com.springboot.books.controller;

import com.springboot.books.dto.request.AuthorReqDto;
import com.springboot.books.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/author")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;
    /*
    Body: {
        name: "",
        username: "",
        password: ""
    }
    * */
    @PostMapping("/add")
    public void insert(@Valid @RequestBody AuthorReqDto authorReqDto){

        authorService.insert(authorReqDto);
    }
}
