package com.library.management.controller;

import com.library.management.entity.BorrowRecord;
import com.library.management.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    // =========================
    // ADMIN & USER
    // =========================

    // Borrow a book
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping
    public BorrowRecord borrowBook(@RequestParam Long bookId,
                                   @RequestParam Long userId) {

        return borrowRecordService.borrowBook(bookId, userId);
    }

    // Return a book
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PutMapping("/return/{id}")
    public BorrowRecord returnBook(@PathVariable Long id) {

        return borrowRecordService.returnBook(id);
    }

    // View all borrow records
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<BorrowRecord> getAllBorrowRecords() {

        return borrowRecordService.getAllBorrowRecords();
    }

    // View borrow record by ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public BorrowRecord getBorrowRecord(@PathVariable Long id) {

        return borrowRecordService.getBorrowRecordById(id);
    }

    // View borrow history
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/user/{userId}")
    public List<BorrowRecord> getBorrowHistory(@PathVariable Long userId) {

        return borrowRecordService.getBorrowHistory(userId);
    }
}