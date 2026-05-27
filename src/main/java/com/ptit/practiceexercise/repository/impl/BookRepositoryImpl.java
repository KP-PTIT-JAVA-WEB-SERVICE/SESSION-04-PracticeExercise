package com.ptit.practiceexercise.repository.impl;

import com.ptit.practiceexercise.model.Book;
import com.ptit.practiceexercise.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository // Đặt đúng vị trí tại Class Implementation
public class BookRepositoryImpl implements BookRepository {
    private final Map<String, Book> books = new HashMap<>();

    @PostConstruct
    public void generateData() {
        books.put("978-0132350884", new Book("978-0132350884", "Clean Code", "Robert C. Martin", "Technology", 5));
        books.put("978-0201616224", new Book("978-0201616224", "The Pragmatic Programmer", "Andrew Hunt", "Technology", 3));
        books.put("978-0061965784", new Book("978-0061965784", "To Kill a Mockingbird", "Harper Lee", "Fiction", 8));
    }

    @Override
    public List<Book> findAll() {
        return books.values().stream().toList();
    }

    @Override
    public Book findByIsbn(String isbn) {
        return books.get(isbn);
    }

    @Override
    public Book save(Book book) {
        books.put(book.getIsbn(), book);
        return book;
    }

    @Override
    public void delete(String isbn) {
        books.remove(isbn);
    }
}