
package com.assignment.gradecalculator.repository;

import com.assignment.gradecalculator.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
