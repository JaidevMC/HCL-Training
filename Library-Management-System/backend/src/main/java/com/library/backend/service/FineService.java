package com.library.backend.service;

import com.library.backend.Borrowing;
import com.library.backend.Fine;
import com.library.backend.repository.FineRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;

@Service
public class FineService {

    private final FineRepository fineRepository;

    @Value("${library.fine-per-day.student}")
    private double studentFinePerDay;

    @Value("${library.fine-per-day.faculty}")
    private double facultyFinePerDay;

    public FineService(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    public void calculateFine(Borrowing borrowing) {

        long lateDays = ChronoUnit.DAYS.between(
                borrowing.getDueDate(),
                borrowing.getReturnDate()
        );

        if (lateDays <= 0) {
            return;
        }

        double finePerDay;

        String memberType =
                borrowing.getMember().getMembershipType();

        if (memberType.equalsIgnoreCase("Student")) {
            finePerDay = studentFinePerDay;
        } else if (memberType.equalsIgnoreCase("Faculty")) {
            finePerDay = facultyFinePerDay;
        } else {
            throw new IllegalArgumentException("Invalid member type");
        }

        double amount = lateDays * finePerDay;

        Fine fine = new Fine(
                borrowing,
                borrowing.getMember(),
                borrowing.getMember().getName(),
                (int) lateDays,
                amount,
                "PENDING",
                borrowing.getReturnDate()
        );

        fineRepository.save(fine);
    }
}