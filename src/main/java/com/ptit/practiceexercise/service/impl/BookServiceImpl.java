package com.ptit.practiceexercise.service.impl;

import com.ptit.practiceexercise.exception.BadRequestException;
import com.ptit.practiceexercise.exception.ResourceNotFoundException;
import com.ptit.practiceexercise.model.Book;
import com.ptit.practiceexercise.repository.BookRepository;
import com.ptit.practiceexercise.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service // Đặt đúng vị trí tại Class Implementation
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks(String genre, String author) {
        List<Book> allBooks = bookRepository.findAll();

        // Bước 3: Lọc theo @RequestParam (Nếu truyền thì lọc, không thì trả hết)
        return allBooks.stream()
                .filter(book -> (genre == null || genre.isBlank() || book.getGenre().equalsIgnoreCase(genre)))
                .filter(book -> (author == null || author.isBlank() || book.getAuthor().equalsIgnoreCase(author)))
                .collect(Collectors.toList());
    }

    @Override
    public Book getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn);
        // BẪY 1: Nếu ISBN không tồn tại -> Ném lỗi Tự tạo, không trả về null
        if (book == null) {
            throw new ResourceNotFoundException("Không tìm thấy sách với mã ISBN: " + isbn);
        }
        return book;
    }

    @Override
    public Book createBook(Book book) {
        if (book == null || book.getIsbn() == null || book.getTitle() == null) {

            // 1. Tạo một Object mẫu chứa các gợi ý kiểu dữ liệu
            Book sampleBody = new Book(
                    "string (Bắt buộc, VD: 978-0132350884)",
                    "string (Bắt buộc, Tên sách)",
                    "string (Tên tác giả)",
                    "string (Thể loại)",
                    0 // integer (Số lượng > 0)
            );

            // 2. Ném lỗi kèm theo Object mẫu này
            throw new BadRequestException(
                    "Thiếu dữ liệu bắt buộc! Vui lòng gửi JSON Request Body theo cấu trúc mẫu bên dưới.",
                    sampleBody
            );
        }

        // BẪY 3 & Bước 3: Kiểm tra trùng lặp ISBN khi POST sách mới
        if (bookRepository.findByIsbn(book.getIsbn()) != null) {
            throw new BadRequestException("Thêm thất bại! Sách với mã ISBN này đã tồn tại trong hệ thống.");
        }
        if (book.getStock() != null && book.getStock() < 0) {
            throw new BadRequestException("Số lượng tồn kho ban đầu không thể âm.");
        }
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(String isbn, Book updatedBookInfo) {
        // Kiểm tra xem sách có tồn tại trước khi PUT sửa đổi không
        Book existingBook = getBookByIsbn(isbn);

        existingBook.setTitle(updatedBookInfo.getTitle());
        existingBook.setAuthor(updatedBookInfo.getAuthor());
        existingBook.setGenre(updatedBookInfo.getGenre());
        if (updatedBookInfo.getStock() != null) {
            if (updatedBookInfo.getStock() < 0) throw new BadRequestException("Tồn kho không được âm");
            existingBook.setStock(updatedBookInfo.getStock());
        }

        return bookRepository.save(existingBook);
    }

    @Override
    public Book updateStock(String isbn, Integer stock) {
        Book existingBook = getBookByIsbn(isbn);

        // BẪY 2: Kiểm tra tồn kho có bị truyền số âm hay không khi PATCH
        if (stock == null || stock < 0) {
            throw new BadRequestException("Cập nhật thất bại! Số lượng tồn kho không được nhỏ hơn 0 (Dữ liệu truyền vào: " + stock + ")");
        }

        existingBook.setStock(stock);
        return bookRepository.save(existingBook);
    }

    @Override
    public void deleteBook(String isbn) {
        Book existingBook = getBookByIsbn(isbn);

        // Bước 3: Ràng buộc nghiệp vụ DELETE: Nếu stock > 0 thì từ chối xóa
        if (existingBook.getStock() > 0) {
            throw new BadRequestException("Từ chối xóa! Sách hiện vẫn còn trong kho (Tồn kho: " + existingBook.getStock() + "). Chỉ thanh lý khi tồn kho bằng 0.");
        }

        bookRepository.delete(isbn);
    }
}