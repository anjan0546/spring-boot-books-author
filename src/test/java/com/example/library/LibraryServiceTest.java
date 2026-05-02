package com.example.library.service;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibraryServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private LibraryService libraryService;

    @Test
    public void testGetAllAuthors() {
        Author a1 = new Author("A1", "N1", "B1");
        Author a2 = new Author("A2", "N2", "B2");
        when(authorRepository.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<Author> authors = libraryService.getAllAuthors();
        assertEquals(2, authors.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    public void testSaveBook() {
        Author author = new Author();
        author.setId(1L);
        Book book = new Book("T1", "G1", 2020, 10.0, author);
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book savedBook = libraryService.saveBook(book);
        assertNotNull(savedBook);
        assertEquals("T1", savedBook.getTitle());
    }
}
