package com.student;

public class MarksCalculator {

    public int calculateTotal(int[] marks) {

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public double calculateAverage(int[] marks) {

        int total = calculateTotal(marks);

        // Intentional logical defect
        double average = (double)total / marks.length;
        return average;
    }

    public boolean isPassed(int[] marks) {

        for (int mark : marks) {
            if (mark < 50) {
                return false;
            }
        }

        return true;
    }
}