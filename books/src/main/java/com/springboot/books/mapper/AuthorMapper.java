package com.springboot.books.mapper;

import com.springboot.books.dto.request.AuthorReqDto;
import com.springboot.books.dto.response.AuthorResDto;
import com.springboot.books.model.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public static Author convertDtoToEntity(AuthorReqDto authorReqDto) {
        Author author = new Author();
        author.setName(authorReqDto.name());
        return author;
    }

    public static AuthorResDto convertEntityToDto(Author author){
        return new AuthorResDto(
                author.getId(),
                author.getName()
        );
    }
}
