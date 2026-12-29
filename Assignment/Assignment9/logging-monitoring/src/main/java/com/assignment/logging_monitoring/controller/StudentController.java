
package com.assignment.logging_monitoring.controller;

import com.assignment.logging_monitoring.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students/register")
    public String registerStudent(
            @RequestParam String name,
            @RequestParam int age) {

        return studentService.registerStudent(name, age);
    }

    @GetMapping("/students/test-error")
    public String testError() {

        return studentService.simulateServiceFailure();
    }
}
