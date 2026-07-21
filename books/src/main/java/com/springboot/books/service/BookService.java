package com.springboot.books.service;

import com.springboot.books.dto.request.BookReqDto;
import com.springboot.books.dto.response.BookResDto;
import com.springboot.books.exception.ResourceNotFoundException;
import com.springboot.books.mapper.BookMapper;
import com.springboot.books.model.Author;
import com.springboot.books.model.Book;
import com.springboot.books.repository.AuthorRepository;
import com.springboot.books.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public void insert(String authorUsername, BookReqDto bookReqDto) {
        // Step 1: Fetch Author using given username, role of author decides ownership of the book
        Author author = authorRepository.findByUserUsername(authorUsername);

        // Validate isbn is unique
        if(bookRepository.existsByIsbn(bookReqDto.isbn()))
            throw new IllegalArgumentException("ISBN already exists");

        // Step 2: Map bookReqDto to Book entity
        Book book = BookMapper.convertDtoToEntity(bookReqDto);

        // Step 3: Attach author to book and Save book in DB
        book.setAuthor(author);
        bookRepository.save(book);
    }

    public List<BookResDto> getAll(int page, int size) {
        if(size == 0)
            throw new RuntimeException("Size has to be more than 0");
        // Work with Pagination
        Pageable pageable = PageRequest.of(page,size);

        // Fetch all the books which is active
        List<Book> list = bookRepository.fetchAll(pageable).getContent();

        // Convert List<Book> to List<BookResDto>
        // Tip: Convert Single Book to Single BookResDto
        return list
                .stream()
                .map(BookMapper::convertEntityToDto)
                .toList();
    }

    public BookResDto getByIsbn(String isbn) {
        // If isbn is found, we return Dto
        Book book = bookRepository.fetchByIsbn(isbn)
                .orElseThrow(()-> new ResourceNotFoundException("Book isbn Invalid"));

        // Map Book entity to dto
        return BookMapper.convertEntityToDto(book);
    }

    public void update(String isbn, @Valid BookReqDto bookReqDto) {
        // Validate this isbn, to check if it exists
        Book bookDB = bookRepository.fetchByIsbn(isbn) // This bookDb comes from the database having isbn.
                .orElseThrow(()-> new ResourceNotFoundException("Book isbn Invalid"));

        // Replace the fields of bookDB [old] with bookReqDto [New]
        bookDB.setTitle(bookReqDto.title());
        bookDB.setPublicationYear(bookReqDto.publicationYear());

        // Re-save it in DB
        bookRepository.save(bookDB);
    }

    public void delete(String isbn) {
        // Validate this isbn, to check if it exists
        Book book = bookRepository.fetchByIsbn(isbn)
                .orElseThrow(()-> new ResourceNotFoundException("Book isbn Invalid"));

        // In soft delete, we flip the isActive boolean from true to false
        book.setActive(false);

        // Now save it in Db
        bookRepository.save(book);
    }

}
