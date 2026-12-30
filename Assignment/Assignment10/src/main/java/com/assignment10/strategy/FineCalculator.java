package com.assignment10.strategy;

public class FineCalculator {

    private FineCalculationStrategy strategy;

    public FineCalculator(FineCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FineCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(int overdueDays) {

        return strategy.calculateFine(overdueDays);
    }
}