package com.ptit.practiceexercise.service;

import com.ptit.practiceexercise.model.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks(String genre, String author);
    Book getBookByIsbn(String isbn);
    Book createBook(Book book);
    Book updateBook(String isbn, Book book);
    Book updateStock(String isbn, Integer stock);
    void deleteBook(String isbn);
}