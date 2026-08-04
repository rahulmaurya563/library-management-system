package com.library.management.controller;

import com.library.management.entity.Book;
import com.library.management.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Add a new book
    @PostMapping
     public Book addBook(@Valid @RequestBody Book book) {
    return bookService.saveBook(book);
     }

    // Get books with pagination
    @GetMapping
        public Page<Book> getAllBooks(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return bookService.getBooks(page, size);
}
    @GetMapping("/search")
     public List<Book> searchBooksByTitle(@RequestParam String title) {
     return bookService.searchBooksByTitle(title);
    }
    @GetMapping("/{id}")
     public Book getBookById(@PathVariable Long id) {
     return bookService.getBookById(id);
    }
    @PutMapping("/{id}")
     public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
     return bookService.updateBook(id, book);
    }
    // Delete a book
@DeleteMapping("/{id}")
public String deleteBook(@PathVariable Long id) {
    bookService.deleteBook(id);
    return "Book deleted successfully!";
}
@GetMapping("/search/title")
public List<Book> searchByTitle(@RequestParam String title) {
    return bookService.searchByTitle(title);
}

@GetMapping("/search/author")
public List<Book> searchByAuthor(@RequestParam String author) {
    return bookService.searchByAuthor(author);
}

@GetMapping("/search/isbn")
public Book searchByIsbn(@RequestParam String isbn) {
    return bookService.searchByIsbn(isbn);
}
}