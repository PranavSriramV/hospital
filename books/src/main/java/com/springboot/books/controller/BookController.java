package com.springboot.books.controller;

import com.springboot.books.dto.request.BookReqDto;
import com.springboot.books.dto.response.BookResDto;
import com.springboot.books.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    /**
     Body: {
     "title" : "",
     "isbn" : "978-0-13-468599-1",
     "publicationYear" :
     }
     */
    @PostMapping("/add") //api/book/add
    public void insert(Principal principal,
                       @Valid @RequestBody BookReqDto bookReqDto){
        String authorUsername = principal.getName();
        bookService.insert(authorUsername, bookReqDto);
    }

    @GetMapping("/get-all")
    public List<BookResDto> getAll(@RequestParam(required = false, defaultValue = "0") Integer page,
                                   @RequestParam(required = false, defaultValue = "20") Integer size){
        return bookService.getAll(page,size);
    }

    @GetMapping("/get-one/{isbn}")
    public BookResDto getByIsbn(@PathVariable String isbn) {
        return bookService.getByIsbn(isbn);
    }

    @DeleteMapping("/delete/{isbn}")
    public void delete(@PathVariable String isbn){
        bookService.delete(isbn);
    }


    @PutMapping("/update/{isbn}")
    public void update(@PathVariable String isbn,
                       @Valid @RequestBody BookReqDto bookReqDto){
        bookService.update(isbn, bookReqDto);
    }
}
