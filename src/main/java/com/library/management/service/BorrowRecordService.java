package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.entity.BorrowRecord;
import com.library.management.entity.Fine;
import com.library.management.entity.User;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.repository.FineRepository;
import com.library.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FineRepository fineRepository;

    // Borrow Book
    public BorrowRecord borrowBook(Long bookId, Long userId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book is out of stock");
        }

        // Reduce available quantity
        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        // Create borrow record
        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setUser(user);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(7));
        record.setReturnDate(null);

        return borrowRecordRepository.save(record);
    }

    // Return Book
    public BorrowRecord returnBook(Long borrowId) {

        BorrowRecord record = borrowRecordRepository.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Borrow record not found"));

        // Already returned
        if (record.getReturnDate() != null) {
            throw new RuntimeException("Book has already been returned");
        }

        // Increase book quantity
        Book book = record.getBook();
        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);

        // Set return date
        record.setReturnDate(LocalDate.now());

        BorrowRecord updatedRecord = borrowRecordRepository.save(record);

        // Fine calculation
        if (updatedRecord.getReturnDate().isAfter(updatedRecord.getDueDate())) {

            long lateDays = ChronoUnit.DAYS.between(
                    updatedRecord.getDueDate(),
                    updatedRecord.getReturnDate());

            Fine fine = new Fine();
            fine.setBorrowRecord(updatedRecord);
            fine.setAmount(lateDays * 10); // ₹10 per day
            fine.setPaid(false);

            fineRepository.save(fine);

            System.out.println("Fine Created: ₹" + fine.getAmount());
        }

        return updatedRecord;
    }
    // Get all borrow records
public List<BorrowRecord> getAllBorrowRecords() {
    return borrowRecordRepository.findAll();
}

// Get borrow record by id
public BorrowRecord getBorrowRecordById(Long id) {

    return borrowRecordRepository.findById(id)
            .orElse(null);
}

// Get borrow history of a user
public List<BorrowRecord> getBorrowHistory(Long userId) {

    return borrowRecordRepository.findByUserId(userId);
}
}