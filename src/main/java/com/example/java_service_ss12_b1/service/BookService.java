package com.example.java_service_ss12_b1.service;

import com.example.java_service_ss12_b1.model.Book;

import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book findById(Long id);

    Book save(Book book);

    Book update(Long id, Book book);

    void delete(Long id);
}