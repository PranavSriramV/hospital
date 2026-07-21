package com.springboot.books.service;

import com.springboot.books.dto.response.BookResDto;
import com.springboot.books.exception.ResourceNotFoundException;
import com.springboot.books.mapper.BookMapper;
import com.springboot.books.model.Author;
import com.springboot.books.model.Book;
import com.springboot.books.repository.AuthorRepository;
import com.springboot.books.repository.BookRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {
    @InjectMocks
    private BookService bookService;

    @Mock
    private BookRepository bookRepository;
    @Mock
    private AuthorRepository authorRepository;

    private Author author1;
    private Book book1;

    private Author author2;
    private Book book2;

    private Author author3;
    private Book book3;
    @BeforeEach
    public void init(){
        author1 = new Author(1L,"J.K. Rowling", null);
        book1 = new Book(1L,"Harry Potter","978-0-13-468599-1",1997,true, author1);

        author2 = new Author(2L,"George Orwell", null);
        book2 = new Book(2L,"1984","978-0-45-152493-5",1949,true, author2);

        author3 = new Author(3L,"Agatha Christie", null);
        book3 = new Book(3L,"Poirot","978-0-00-711931-8",1934,true, author3);
    }

    @Test
    public void getByIsbnTestPresent(){
        /*
        when bookRepository.fetchByIsbn(...) gets called,
        it will ignore whatever comes out of the DB.
        and it will return book1
        * */
        when(bookRepository.fetchByIsbn("978-0-13-468599-1")).thenReturn(Optional.of(book1));
        BookResDto bookResDto = BookMapper.convertEntityToDto(book1);
        /*
        the actual call: bookService.getByIsbn(isbn) gives a Dto using BookMapper
        My Expected Call[which returns book1 obj] is also converted to Dto using same Mapper
        * */
        Assertions.assertEquals(bookResDto , bookService.getByIsbn("978-0-13-468599-1"));

        verify(bookRepository, times(1)).fetchByIsbn("978-0-13-468599-1");
    }

    @Test
    public void getByIsbnTestNotPresent(){
        // When invalid isbn is passed, we get Empty optional which means DB has no book.
        when(bookRepository.fetchByIsbn("invalid-isbn")).thenReturn(Optional.empty());

        Assertions.assertEquals("Book isbn Invalid" ,
                Assertions.assertThrows(ResourceNotFoundException.class, ()-> {
                    bookService.getByIsbn("invalid-isbn");
                }).getMessage() );

    }

    @Test
    public void getAllTest(){
        int page=0;

        int size=2;
        Pageable pageable1= PageRequest.of(page,size);
        Page<Book> pageBook=new PageImpl<>(List.of(book1,book2));
        when(bookRepository.fetchAll(pageable1)).thenReturn(pageBook);

        size=3;
        Pageable pageable2 =  PageRequest.of(page,size);
        pageBook = new PageImpl<>(List.of(book1,book2,book3));
        when(bookRepository.fetchAll(pageable2)).thenReturn(pageBook);

        Assertions.assertEquals(2,bookService.getAll(0,2).size());
        Assertions.assertEquals(3 , bookService.getAll(0,3).size());
        Assertions.assertThrows(RuntimeException.class, ()-> bookService.getAll(0,0));

        verify(bookRepository, times(1)).fetchAll(pageable1);
        verify(bookRepository, times(1)).fetchAll(pageable2);
    }

    @Test
    public void deleteTest(){
        // Prepare and Mock
        when(bookRepository.fetchByIsbn("978-0-13-468599-1")).thenReturn(Optional.of(book1));

        // Actual Call
        bookService.delete("978-0-13-468599-1");

        // Verify: soft delete must call save, never deleteById
        verify(bookRepository, times(1)).fetchByIsbn("978-0-13-468599-1");
        verify(bookRepository, times(1)).save(book1);
        verify(bookRepository, never()).deleteById(anyLong());
        Assertions.assertFalse(book1.isActive());
    }
    @Test
    public void deleteTestNotFound() {
        // Prepare for Exception
        when(bookRepository.fetchByIsbn("invalid-isbn")).thenReturn(Optional.empty());

        // Actual Call with ResourceNotFoundException
        Assertions.assertEquals("Book isbn Invalid",
                Assertions.assertThrows(ResourceNotFoundException.class, () -> bookService.delete("invalid-isbn"))
                        .getMessage());

        // verify : that save method is never getting called...
        verify(bookRepository, never()).save(any(Book.class));

    }
}

