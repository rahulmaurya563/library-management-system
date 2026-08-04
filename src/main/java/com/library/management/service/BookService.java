package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Save a book
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }
    // Delete a book
     public void deleteBook(Long id) {
     bookRepository.deleteById(id);
     }
    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    public Book getBookById(Long id) {
    return bookRepository.findById(id).orElse(null);
    }
    public Book updateBook(Long id, Book updatedBook) {

    Book book = bookRepository.findById(id).orElse(null);

    if (book != null) {
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());
        book.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(book);
    }

    return null;
    }
    public List<Book> searchBooksByTitle(String title) {
    return bookRepository.findByTitleContainingIgnoreCase(title);
}
public List<Book> searchBooksByAuthor(String author) {
    return bookRepository.findByAuthorContainingIgnoreCase(author);
}
public List<Book> searchByTitle(String title) {
    return bookRepository.findByTitleContainingIgnoreCase(title);
}

public List<Book> searchByAuthor(String author) {
    return bookRepository.findByAuthorContainingIgnoreCase(author);
}

public Book searchByIsbn(String isbn) {
    return bookRepository.findByIsbn(isbn).orElse(null);
}
public Page<Book> getBooks(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return bookRepository.findAll(pageable);
}
}