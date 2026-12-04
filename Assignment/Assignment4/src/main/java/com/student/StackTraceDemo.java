package com.student;

public class StackTraceDemo {

    public static void main(String[] args) {

        int[] marks = {85, 76, 92};

        // Intentional runtime exception
        System.out.println(marks[5]);
    }
}