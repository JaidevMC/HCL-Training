package com.library.backend;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Borrowing borrowing;

    @ManyToOne
    private Member member;
    private String memberName;

    private int lateDays;

    private double amount;

    private String status;

    private LocalDate fineDate;

    public Fine() {
    }

    public Fine(Borrowing borrowing, Member member,
                String memberName,
                int lateDays, double amount,
                String status, LocalDate fineDate) {

        this.borrowing = borrowing;
        this.member = member;
        this.memberName = memberName;
        this.lateDays = lateDays;
        this.amount = amount;
        this.status = status;
        this.fineDate = fineDate;
    }

    public Long getId() {
        return id;
    }

    public Borrowing getBorrowing() {
        return borrowing;
    }

    public Member getMember() {
        return member;
    }

    public String getMemberName() { return memberName; }

    public int getLateDays() {
        return lateDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getFineDate() {
        return fineDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}