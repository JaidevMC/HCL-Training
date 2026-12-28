
package com.assignment.gradecalculator.controller;

import com.assignment.gradecalculator.dto.StudentRequest;
import com.assignment.gradecalculator.entity.Student;
import com.assignment.gradecalculator.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(
            @Valid @RequestBody StudentRequest request) {

        return studentService.saveStudent(
                request.name(),
                request.marks()
        );
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudent(id);
    }
}
