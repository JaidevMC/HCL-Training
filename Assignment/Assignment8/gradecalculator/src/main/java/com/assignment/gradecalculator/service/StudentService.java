
package com.assignment.gradecalculator.service;

import com.assignment.gradecalculator.entity.Student;
import com.assignment.gradecalculator.repository.StudentRepository;
import org.springframework.stereotype.Service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GradeCalculatorService gradeCalculatorService;

    public StudentService(
            StudentRepository studentRepository,
            GradeCalculatorService gradeCalculatorService) {

        this.studentRepository = studentRepository;
        this.gradeCalculatorService = gradeCalculatorService;
    }

    public Student saveStudent(String name, int marks) {

        String grade = gradeCalculatorService.calculateGrade(marks);

        Student student = new Student(name, marks, grade);

        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Student not found"
                        ));
    }
}
