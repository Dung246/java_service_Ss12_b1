package com.example.java_service_ss12_b1.service;

import com.example.java_service_ss12_b1.model.Book;
import com.example.java_service_ss12_b1.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    public BookServiceImpl() {
        books.add(new Book(currentId++, "Đắc Nhân Tâm", "Bàng Trọng Tú", 20.0));
        books.add(new Book(currentId++, "Gemini Pro", "Nguyễn Tiến Thànhh", 25.0));
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book save(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    @Override
    public Book update(Long id, Book updatedBook) {
        Book existingBook = findById(id);
        if (existingBook == null) {return null;}
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());
        return existingBook;
    }

    @Override
    public void delete(Long id) {
        Book existingBook = findById(id);
        if (existingBook != null) {
            books.remove(existingBook);
        }
    }
}