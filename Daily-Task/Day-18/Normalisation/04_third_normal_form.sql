
USE college_registration;

CREATE TABLE faculty (
    faculty_id INT PRIMARY KEY,
    faculty_name VARCHAR(100)
);

CREATE TABLE courses_3nf (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    faculty_id INT,
    fees DECIMAL(10,2),

    FOREIGN KEY (faculty_id)
        REFERENCES faculty(faculty_id)
);

CREATE TABLE students_3nf (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100)
);

CREATE TABLE registrations_3nf (
    registration_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,

    FOREIGN KEY (student_id)
        REFERENCES students_3nf(student_id),

    FOREIGN KEY (course_id)
        REFERENCES courses_3nf(course_id)
);

INSERT INTO faculty VALUES
(11, 'Ravi'),
(12, 'Kumar'),
(13, 'Smith');

INSERT INTO courses_3nf VALUES
(1, 'Java', 11, 5000),
(2, 'Python', 12, 4000),
(3, 'DBMS', 13, 3000);

INSERT INTO students_3nf VALUES
(101, 'Arun'),
(102, 'Kumar'),
(103, 'Ravi');

INSERT INTO registrations_3nf VALUES
(1, 101, 1),
(2, 101, 2),
(3, 102, 1),
(4, 103, 2),
(5, 103, 3);

SELECT * FROM faculty;
SELECT * FROM courses_3nf;
SELECT * FROM students_3nf;
SELECT * FROM registrations_3nf;

SELECT
    s.student_name,
    c.course_name,
    f.faculty_name,
    c.fees
FROM registrations_3nf r
JOIN students_3nf s
    ON r.student_id = s.student_id
JOIN courses_3nf c
    ON r.course_id = c.course_id
JOIN faculty f
    ON c.faculty_id = f.faculty_id;
