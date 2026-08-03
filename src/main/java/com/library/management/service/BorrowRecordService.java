package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.entity.BorrowRecord;
import com.library.management.entity.Member;
import com.library.management.entity.Fine;
import com.library.management.repository.BookRepository;
import com.library.management.repository.BorrowRecordRepository;
import com.library.management.repository.MemberRepository;
import com.library.management.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private FineRepository fineRepository;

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
        record.setDueDate(LocalDate.now().plusDays(7));
        record.setReturnDate(null);
        record.setStatus("BORROWED");

        return borrowRecordRepository.save(record);
    }

    // Return Book
    public BorrowRecord returnBook(Long borrowId) {

        BorrowRecord record = borrowRecordRepository.findById(borrowId).orElse(null);

        if (record == null) {
            return null;
        }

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

        BorrowRecord updatedRecord = borrowRecordRepository.save(record);

        // Create fine if returned late
        if (updatedRecord.getReturnDate().isAfter(updatedRecord.getDueDate())) {

            long lateDays = ChronoUnit.DAYS.between(
                    updatedRecord.getDueDate(),
                    updatedRecord.getReturnDate());

            Fine fine = new Fine();
            fine.setBorrowRecord(updatedRecord);
            fine.setAmount(lateDays * 10);
            fine.setPaid(false);

            fineRepository.save(fine);

            System.out.println("Fine Created: ₹" + fine.getAmount());
        }

        return updatedRecord;
    }
}