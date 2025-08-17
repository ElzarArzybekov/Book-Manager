package com.example.bookmanager.service;

import com.example.bookmanager.entity.Book;
import com.example.bookmanager.entity.User;
import com.example.bookmanager.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public Book createBook(Book book, User user) {
        book.setUser(user);
        return bookRepository.save(book);
    }
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    public List<Book> getBooksByUsername(String username) {
        return bookRepository.findByUserUsername(username);
    }
}
