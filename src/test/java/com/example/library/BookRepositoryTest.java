package com.example.library.repository;

import com.example.library.model.Author;
import com.example.library.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    @Test
    public void testFindAllWithAuthors() {
        Author author = new Author("John Doe", "USA", "Bio");
        entityManager.persist(author);

        Book book = new Book("Sample Book", "Fiction", 2021, 25.0, author);
        entityManager.persist(book);
        entityManager.flush();

        List<Book> books = bookRepository.findAllWithAuthors();
        assertFalse(books.isEmpty());
    }
}
