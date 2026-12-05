-- 1. Create Database and Tables

CREATE DATABASE IF NOT EXISTS assignment5_db;
USE assignment5_db;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    age INT,
    department VARCHAR(50),
    email VARCHAR(100) UNIQUE
) ENGINE=InnoDB;

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration INT,
    fee DECIMAL(10,2)
) ENGINE=InnoDB;

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE,
    marks INT,
    FOREIGN KEY (student_id)
        REFERENCES Student(student_id),
    FOREIGN KEY (course_id)
        REFERENCES Course(course_id),
    UNIQUE (student_id, course_id)
) ENGINE=InnoDB;

SHOW TABLES;


-- 2. Insert Student, Course and Enrollment Records

-- Insert 10 student records

INSERT INTO Student VALUES
(1, 'Arun', 20, 'ECE', 'arun@example.com'),
(2, 'Priya', 21, 'CSE', 'priya@example.com'),
(3, 'Kumar', 20, 'IT', 'kumar@example.com'),
(4, 'Divya', 22, 'ECE', 'divya@example.com'),
(5, 'Rahul', 21, 'CSE', 'rahul@example.com'),
(6, 'Sneha', 20, 'IT', 'sneha@example.com'),
(7, 'Vijay', 22, 'EEE', 'vijay@example.com'),
(8, 'Anitha', 21, 'ECE', 'anitha@example.com'),
(9, 'Karthik', 20, 'CSE', 'karthik@example.com'),
(10, 'Meena', 22, 'IT', 'meena@example.com');

-- Insert 5 course records

INSERT INTO Course VALUES
(101, 'Java Programming', 30, 5000),
(102, 'SQL and Database', 25, 4000),
(103, 'Web Development', 45, 7000),
(104, 'Python Programming', 30, 4500),
(105, 'Cloud Computing', 40, 8000);

-- Insert enrollment records

INSERT INTO Enrollment VALUES
(1, 1, 101, '2026-12-01', 85),
(2, 2, 101, '2026-12-01', 90),
(3, 3, 102, '2026-12-02', 78),
(4, 4, 102, '2026-12-02', 88),
(5, 5, 103, '2026-12-03', 92),
(6, 6, 103, '2026-12-03', 80),
(7, 7, 104, '2026-12-04', 75),
(8, 8, 104, '2026-12-04', 95),
(9, 9, 105, '2026-12-05', 89),
(10, 1, 102, '2026-12-05', 91);

-- Display all records

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;


-- 3. SELECT Queries

-- WHERE: Display ECE students

SELECT * FROM Student
WHERE department = 'ECE';

-- IN: Display CSE and IT students

SELECT * FROM Student
WHERE department IN ('CSE', 'IT');

-- BETWEEN: Display courses within a fee range

SELECT * FROM Course
WHERE fee BETWEEN 4000 AND 6000;

-- LIKE: Display students whose names start with A

SELECT * FROM Student
WHERE student_name LIKE 'A%';


-- 4. JOIN Queries

-- INNER JOIN: Display enrolled students

SELECT s.student_id,
       s.student_name,
       c.course_name,
       e.marks
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;

-- LEFT JOIN: Display all students

SELECT s.student_id,
       s.student_name,
       c.course_name,
       e.marks
FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id
LEFT JOIN Course c
ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;


-- 5. Course-wise Report

-- GROUP BY, HAVING, COUNT and AVG

SELECT c.course_id,
       c.course_name,
       COUNT(e.student_id) AS total_students,
       ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
INNER JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.student_id) >= 2
ORDER BY c.course_id;


-- 6. Transaction Management

-- Display original course fee

SELECT * FROM Course
WHERE course_id = 101;

-- COMMIT Demonstration

START TRANSACTION;

UPDATE Course
SET fee = 5500
WHERE course_id = 101;

COMMIT;

-- Display permanently updated fee

SELECT * FROM Course
WHERE course_id = 101;


-- ROLLBACK Demonstration

START TRANSACTION;

UPDATE Course
SET fee = 9000
WHERE course_id = 101;

-- Display fee before rollback

SELECT * FROM Course
WHERE course_id = 101;

ROLLBACK;

-- Display fee after rollback

SELECT * FROM Course
WHERE course_id = 101;