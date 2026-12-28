
package com.assignment.gradecalculator.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorServiceTest {

    private final GradeCalculatorService service =
            new GradeCalculatorService();

    @Test
    void shouldReturnGradeA() {
        assertEquals("A", service.calculateGrade(95));
    }

    @Test
    void shouldReturnGradeB() {
        assertEquals("B", service.calculateGrade(80));
    }

    @Test
    void shouldReturnGradeC() {
        assertEquals("C", service.calculateGrade(60));
    }

    @Test
    void shouldReturnGradeF() {
        assertEquals("F", service.calculateGrade(30));
    }

    @Test
    void shouldRejectInvalidMarks() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.calculateGrade(110)
        );
    }
}
