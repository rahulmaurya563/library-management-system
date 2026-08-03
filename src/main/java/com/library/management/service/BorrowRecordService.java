package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.entity.BorrowRecord;
import com.library.management.entity.Member;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    // Borrow Book
    public BorrowRecord borrowBook(Long bookId, Long memberId) {

        Book book = bookRepository.findById(bookId).orElse(null);
        Member member = memberRepository.findById(memberId).orElse(null);

        if (book == null || member == null) {
            return null;
        }

        if (book.getQuantity() <= 0) {
            return null;
        }

        // Reduce quantity
        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        // Create borrow record
        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowDate(LocalDate.now());
        record.setReturnDate(null);
        record.setStatus("BORROWED");

        return borrowRecordRepository.save(record);
    }

    // Return Book
    public BorrowRecord returnBook(Long borrowRecordId) {

        BorrowRecord record =
                borrowRecordRepository.findById(borrowRecordId).orElse(null);

        if (record == null) {
            return null;
        }

        // Already returned
        if ("RETURNED".equals(record.getStatus())) {
            return record;
        }

        // Increase book quantity
        Book book = record.getBook();
        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);

        // Update borrow record
        record.setReturnDate(LocalDate.now());
        record.setStatus("RETURNED");

        return borrowRecordRepository.save(record);
    }
}