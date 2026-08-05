package com.library.management.controller;

import com.library.management.entity.BorrowRecord;
import com.library.management.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/borrow")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    // Borrow Book
    @PostMapping
    public BorrowRecord borrowBook(@RequestParam Long bookId,
                                   @RequestParam Long userId) {

        return borrowRecordService.borrowBook(bookId, userId);
    }

    // Return Book
    @PutMapping("/return/{id}")
    public BorrowRecord returnBook(@PathVariable Long id) {

        return borrowRecordService.returnBook(id);
    }
    // Get all borrow records
@GetMapping
public List<BorrowRecord> getAllBorrowRecords() {
    return borrowRecordService.getAllBorrowRecords();
}

// Get borrow record by ID
@GetMapping("/{id}")
public BorrowRecord getBorrowRecord(@PathVariable Long id) {
    return borrowRecordService.getBorrowRecordById(id);
}

// Get borrow history of a user
@GetMapping("/user/{userId}")
public List<BorrowRecord> getBorrowHistory(@PathVariable Long userId) {
    return borrowRecordService.getBorrowHistory(userId);
}
}