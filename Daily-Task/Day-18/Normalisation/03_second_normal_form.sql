
USE college_registration;

CREATE TABLE students_2nf (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100)
);

CREATE TABLE courses_2nf (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    faculty_id INT,
    faculty_name VARCHAR(100),
    fees DECIMAL(10,2)
);

CREATE TABLE registrations_2nf (
    registration_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,

    FOREIGN KEY (student_id)
        REFERENCES students_2nf(student_id),

    FOREIGN KEY (course_id)
        REFERENCES courses_2nf(course_id)
);

INSERT INTO students_2nf VALUES
(101, 'Arun'),
(102, 'Kumar'),
(103, 'Ravi');

INSERT INTO courses_2nf VALUES
(1, 'Java', 11, 'Ravi', 5000),
(2, 'Python', 12, 'Kumar', 4000),
(3, 'DBMS', 13, 'Smith', 3000);

INSERT INTO registrations_2nf VALUES
(1, 101, 1),
(2, 101, 2),
(3, 102, 1),
(4, 103, 2),
(5, 103, 3);

SELECT * FROM students_2nf;
SELECT * FROM courses_2nf;
SELECT * FROM registrations_2nf;
