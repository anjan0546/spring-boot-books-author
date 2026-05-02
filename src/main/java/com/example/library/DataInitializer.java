package com.example.library;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(LibraryService libraryService) {
        return args -> {
            List<Author> authors = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                Author author = new Author("Author " + i, "Nationality " + i, "Bio for Author " + i);
                authors.add(libraryService.saveAuthor(author));
            }

            for (int i = 1; i <= 10; i++) {
                Author author = authors.get(i - 1);
                Book book = new Book("Book Title " + i, "Genre " + (i % 3 == 0 ? "Fiction" : "Non-Fiction"), 2000 + i, 19.99 + i, author);
                libraryService.saveBook(book);
            }
        };
    }
}
