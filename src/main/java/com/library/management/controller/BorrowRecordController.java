package com.library.management.controller;

import com.library.management.entity.BorrowRecord;
import com.library.management.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    // Borrow Book
    @PostMapping
    public BorrowRecord borrowBook(@RequestParam Long bookId,
                                   @RequestParam Long memberId) {

        return borrowRecordService.borrowBook(bookId, memberId);
    }

    // Return Book
    @PutMapping("/return/{id}")
    public BorrowRecord returnBook(@PathVariable Long id) {

        return borrowRecordService.returnBook(id);
    }
}