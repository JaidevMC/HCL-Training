
package com.assignment.gradecalculator.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorParameterizedTest {

    private final GradeCalculatorService service =
            new GradeCalculatorService();

    @ParameterizedTest
    @CsvSource({
            "0, F",
            "49, F",
            "50, C",
            "74, C",
            "75, B",
            "100, A"
    })
    void shouldCalculateGradeForBoundaryMarks(
            int marks,
            String expectedGrade) {

        assertEquals(
                expectedGrade,
                service.calculateGrade(marks)
        );
    }
}
