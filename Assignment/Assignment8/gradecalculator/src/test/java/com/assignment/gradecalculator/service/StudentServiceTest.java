
package com.assignment.gradecalculator.service;

import com.assignment.gradecalculator.entity.Student;
import com.assignment.gradecalculator.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GradeCalculatorService gradeCalculatorService;

    @InjectMocks
    private StudentService studentService;

    @Test
    void shouldSaveStudentSuccessfully() {

        Student student = new Student("Arun", 85, "B");

        when(gradeCalculatorService.calculateGrade(85))
                .thenReturn("B");

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        Student result =
                studentService.saveStudent("Arun", 85);

        assertEquals("Arun", result.getName());
        assertEquals(85, result.getMarks());
        assertEquals("B", result.getGrade());

        verify(gradeCalculatorService).calculateGrade(85);
        verify(studentRepository).save(any(Student.class));
    }
}
