package com.springboot.books.mapper;

import com.springboot.books.dto.request.BookReqDto;
import com.springboot.books.dto.response.BookResDto;
import com.springboot.books.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public static Book convertDtoToEntity(BookReqDto bookReqDto){
        Book book = new Book();
        book.setTitle(bookReqDto.title());
        book.setIsbn(bookReqDto.isbn());
        book.setPublicationYear(bookReqDto.publicationYear());
        return book;
    }

    public static BookResDto convertEntityToDto(Book book){
        return new BookResDto(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.getAuthor().getName()
        );
    }
}
