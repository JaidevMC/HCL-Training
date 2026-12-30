package com.assignment10.strategy;

public class FacultyFineStrategy implements FineCalculationStrategy {

    @Override
    public double calculateFine(int overdueDays) {

        return overdueDays * 2.0;
    }
}