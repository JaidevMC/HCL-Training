
package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.dto.StudentPatchRequest;
import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.exception.StudentNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException(
                        "Student not found with ID: " + id
                )
            );
    }

    // Add student
    public Student createStudent(StudentRequest request) {
        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setAge(request.getAge());

        return studentRepository.save(student);
    }

    // Update complete student details
    public Student updateStudent(Long id, StudentRequest request) {
        Student student = getStudentById(id);

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setAge(request.getAge());

        return studentRepository.save(student);
    }


    // PATCH - Update selected student details
    public Student patchStudent(Long id, StudentPatchRequest request) {

        Student student = getStudentById(id);

        if (request.getName() != null) {
            student.setName(request.getName());
        }

        if (request.getEmail() != null) {
            student.setEmail(request.getEmail());
        }

        if (request.getDepartment() != null) {
            student.setDepartment(request.getDepartment());
        }

        if (request.getAge() != null) {
            student.setAge(request.getAge());
        }

        return studentRepository.save(student);
    }


    // Delete student
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }
}
