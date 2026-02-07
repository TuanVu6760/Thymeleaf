package com.example.Bai3.service;
import com.example.Bai3.model.Book;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>(List.of(
            new Book(1L, "Lập trình Java", "Tác giả A"),
            new Book(2L, "Spring Boot Cơ Bản", "Tác giả B"),
            new Book(3L, "Microservices với Java", "Tác giả C")
    ));

    private Long nextId = 3L;

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        book.setId(nextId++); // Gán ID mới khi thêm sách
        books.add(book);
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public void updateBook(Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(updatedBook.getId()))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle()); // Cập nhật tiêu đề
                    book.setAuthor(updatedBook.getAuthor()); // Cập nhật tác giả
                });
    }

    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id)); // Xóa sách theo ID
    }
}
