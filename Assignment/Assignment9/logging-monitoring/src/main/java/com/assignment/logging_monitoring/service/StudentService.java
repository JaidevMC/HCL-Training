
package com.assignment.logging_monitoring.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    public String registerStudent(String studentName, int age) {

        logger.debug("Starting student registration");

        if (studentName == null || studentName.isBlank()) {

            logger.warn("Student registration failed: Name is missing");

            return "Student name is required";
        }

        if (age < 18) {

            logger.warn("Student registration failed: Invalid age");

            return "Student must be at least 18 years old";
        }

        logger.info("Student registered successfully");

        return "Student registered successfully";
    }

    public String simulateServiceFailure() {

        try {
            throw new RuntimeException("Database connection failed");

        } catch (RuntimeException exception) {

            logger.error("Student registration service failed", exception);

            return "Student registration could not be completed";
        }
    }
}
