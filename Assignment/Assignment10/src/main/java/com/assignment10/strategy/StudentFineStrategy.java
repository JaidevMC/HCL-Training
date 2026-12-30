package com.assignment10.strategy;

public class StudentFineStrategy implements FineCalculationStrategy {

    @Override
    public double calculateFine(int overdueDays) {

        return overdueDays * 5.0;
    }
}