
package com.hcl.notificationlab.service;

import org.springframework.stereotype.Service;

import com.hcl.notificationlab.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void registerStudent() {
        studentRepository.saveStudent();
    }
}
