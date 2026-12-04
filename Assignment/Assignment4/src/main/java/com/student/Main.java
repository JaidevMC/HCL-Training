package com.student;

public class Main {

    public static void main(String[] args) {

        int[] marks = {85, 76, 92, 68, 88};

        MarksCalculator calculator = new MarksCalculator();

        int total = calculator.calculateTotal(marks);
        double average = calculator.calculateAverage(marks);
        boolean passed = calculator.isPassed(marks);

        System.out.println("STUDENT MARKS REPORT");
        System.out.println("------------------------");

        System.out.println("Student Name : Arun");
        System.out.println("Subjects     : " + marks.length);
        System.out.println("Total Marks  : " + total);
        System.out.println("Average Mark : " + average);
        System.out.println("Result       : " +
                (passed ? "PASS" : "FAIL"));
    }
}