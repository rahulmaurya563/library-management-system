package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Add Book
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // Delete Book
    public void deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id : " + id);
        }

        bookRepository.deleteById(id);
    }

    // Get Books with Pagination and Sorting
    public Page<Book> getBooks(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return bookRepository.findAll(pageable);
    }

    // Get Book By ID
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id : " + id));
    }

    // Update Book
    public Book updateBook(Long id, Book updatedBook) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id : " + id));

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setIsbn(updatedBook.getIsbn());
        book.setQuantity(updatedBook.getQuantity());

        return bookRepository.save(book);
    }

    // Search by Title
    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Search by Author
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Search by ISBN
    public Book searchByIsbn(String isbn) {

        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with ISBN : " + isbn));
    }
}