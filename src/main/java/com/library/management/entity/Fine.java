package com.library.management.entity;

import jakarta.persistence.*;

@Entity
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private boolean paid;

    @OneToOne
    @JoinColumn(name = "borrow_record_id")
    private BorrowRecord borrowRecord;

    public Fine() {
    }

    public Fine(Long id, double amount, boolean paid, BorrowRecord borrowRecord) {
        this.id = id;
        this.amount = amount;
        this.paid = paid;
        this.borrowRecord = borrowRecord;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public BorrowRecord getBorrowRecord() {
        return borrowRecord;
    }

    public void setBorrowRecord(BorrowRecord borrowRecord) {
        this.borrowRecord = borrowRecord;
    }
}