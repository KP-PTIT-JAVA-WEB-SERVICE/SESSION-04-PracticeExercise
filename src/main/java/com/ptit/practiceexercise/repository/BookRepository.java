package com.ptit.practiceexercise.repository;

import com.ptit.practiceexercise.model.Book;
import java.util.List;

public interface BookRepository {
    List<Book> findAll();
    Book findByIsbn(String isbn);
    Book save(Book book);
    void delete(String isbn);
}