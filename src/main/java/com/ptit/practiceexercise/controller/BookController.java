package com.ptit.practiceexercise.controller;

import com.ptit.practiceexercise.model.Book;
import com.ptit.practiceexercise.payload.ApiResponse;
import com.ptit.practiceexercise.payload.StockUpdateRequest;
import com.ptit.practiceexercise.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books") // Định nghĩa Versioning & URL phân cấp tài nguyên chuẩn REST
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // 1. GET /api/v1/books (Hỗ trợ lọc Param)
    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String author) {
        List<Book> books = bookService.getAllBooks(genre, author);
        ApiResponse<List<Book>> response = ApiResponse.success(HttpStatus.OK.value(), "Lấy danh sách sách thành công", books);
        return ResponseEntity.ok(response);
    }

    // 2. GET /api/v1/books/{isbn}
    @GetMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Book>> getBookByIsbn(@PathVariable String isbn) {
        Book book = bookService.getBookByIsbn(isbn);
        ApiResponse<Book> response = ApiResponse.success(HttpStatus.OK.value(), "Tìm thấy chi tiết sách", book);
        return ResponseEntity.ok(response);
    }

    // 3. POST /api/v1/books
    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@RequestBody(required = false) Book book) {
        Book newBook = bookService.createBook(book);
        ApiResponse<Book> response = ApiResponse.success(HttpStatus.CREATED.value(), "Thêm sách mới thành công", newBook);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 4. PUT /api/v1/books/{isbn}
    @PutMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable String isbn, @RequestBody(required = false) Book book) {
        Book updatedBook = bookService.updateBook(isbn, book);
        ApiResponse<Book> response = ApiResponse.success(HttpStatus.OK.value(), "Cập nhật toàn bộ thông tin sách thành công", updatedBook);
        return ResponseEntity.ok(response);
    }

    // 5. PATCH /api/v1/books/{isbn}/stock
    @PatchMapping("/{isbn}/stock")
    public ResponseEntity<ApiResponse<Book>> updateStock(@PathVariable String isbn, @RequestBody(required = false) StockUpdateRequest request) {
        Book updatedBook = bookService.updateStock(isbn, request.getStock());
        ApiResponse<Book> response = ApiResponse.success(HttpStatus.OK.value(), "Cập nhật số lượng tồn kho thành công", updatedBook);
        return ResponseEntity.ok(response);
    }

    // 6. DELETE /api/v1/books/{isbn}
    @DeleteMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable String isbn) {
        bookService.deleteBook(isbn);
        ApiResponse<Void> response = ApiResponse.success(HttpStatus.OK.value(), "Thanh lý (Xóa) sách khỏi hệ thống thành công", null);
        return ResponseEntity.ok(response);
    }
}