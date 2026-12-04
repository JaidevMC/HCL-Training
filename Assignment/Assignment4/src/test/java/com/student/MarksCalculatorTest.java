package com.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MarksCalculatorTest {

    MarksCalculator calculator = new MarksCalculator();

    @Test
    void testTotal() {

        int[] marks = {85, 76, 92, 68, 88};

        assertEquals(409, calculator.calculateTotal(marks));
    }

    @Test
    void testAverage() {

        int[] marks = {85, 76, 92, 68, 88};

        assertEquals(81.8,
                calculator.calculateAverage(marks), 0.001);
    }

    @Test
    void testPassedStudent() {

        int[] marks = {85, 76, 92};

        assertTrue(calculator.isPassed(marks));
    }

    @Test
    void testFailedStudent() {

        int[] marks = {85, 35, 92};

        assertFalse(calculator.isPassed(marks));
    }
}