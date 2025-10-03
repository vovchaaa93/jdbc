package com.example.jdbc;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook (Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook (Long id, Book updatedBook) {
        return bookRepository.update(id, updatedBook);
    }

    public Book getBookById (Long id) {
        return bookRepository.findById(id).orElseThrow(()-> new RuntimeException("Книга не найдена"));
    }

    public List<Book> getAllBooks () {
        return bookRepository.findAll();
    }

    public void deleteBookById (Long id) {
        bookRepository.deleteById(id);
    }
}
