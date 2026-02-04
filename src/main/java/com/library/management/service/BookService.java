package com.library.management.service;

import com.library.management.exception.BookNotFoundException;
import com.library.management.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> library = new ArrayList<>();

    public BookService() {
        library.add(new Book(1, "Java Fundamentals", "James Gosling"));
        library.add(new Book(2, "Spring in Action", "Craig Walls"));
    }

    public List<Book> getAllBooks() {
        return library;
    }

    public Book getBookById(int id) {
        return library.stream()
                .filter(b -> b.id() == id)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book ID " + id + " not found!"));
    }
}
