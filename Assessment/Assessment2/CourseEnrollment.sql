CREATE DATABASE course_enrollment_db;

USE course_enrollment_db;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    admission_date DATE NOT NULL
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CHECK (course_fee > 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CHECK (status IN
        ('ENROLLED', 'COMPLETED', 'CANCELLED')),

    UNIQUE (student_id, course_id)
) ENGINE = InnoDB;

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CHECK (amount >= 0),

    CHECK (payment_status IN
        ('SUCCESS', 'PENDING', 'FAILED'))
) ENGINE = InnoDB;

SHOW TABLES;

INSERT INTO Student VALUES
(1, 'Arun', 'ECE', 'arun@gmail.com', '2024-07-01'),
(2, 'Ravi', 'CSE', 'ravi@gmail.com', '2024-07-01'),
(3, 'Priya', 'ECE', 'priya@gmail.com', '2024-07-02'),
(4, 'Kumar', 'IT', 'kumar@gmail.com', '2024-07-02'),
(5, 'Divya', 'CSE', 'divya@gmail.com', '2024-07-03'),
(6, 'Karthik', 'MECH', 'karthik@gmail.com', '2024-07-03'),
(7, 'Sneha', 'ECE', 'sneha@gmail.com', '2024-07-04'),
(8, 'Vijay', 'IT', 'vijay@gmail.com', '2024-07-04'),
(9, 'Anitha', 'CSE', 'anitha@gmail.com', '2024-07-05'),
(10, 'Rahul', 'EEE', 'rahul@gmail.com', '2024-07-05');

INSERT INTO Course VALUES
(101, 'Java Programming', 'Programming', 10000),
(102, 'SQL Database', 'Database', 8000),
(103, 'Web Development', 'Development', 15000),
(104, 'Artificial Intelligence', 'AI', 25000),
(105, 'Python Basics', 'Programming', 4000);

INSERT INTO Enrollment VALUES
(1, 1, 101, '2026-12-01', 'ENROLLED'),
(2, 1, 102, '2026-12-01', 'ENROLLED'),
(3, 2, 101, '2026-12-01', 'ENROLLED'),
(4, 2, 103, '2026-12-02', 'ENROLLED'),
(5, 3, 101, '2026-12-02', 'ENROLLED'),
(6, 3, 102, '2026-12-02', 'ENROLLED'),
(7, 4, 103, '2026-12-03', 'ENROLLED'),
(8, 4, 104, '2026-12-03', 'ENROLLED'),
(9, 5, 101, '2026-12-03', 'ENROLLED'),
(10, 5, 102, '2026-12-04', 'ENROLLED'),
(11, 6, 105, '2026-12-04', 'ENROLLED'),
(12, 7, 101, '2026-12-04', 'ENROLLED'),
(13, 7, 102, '2026-12-05', 'ENROLLED'),
(14, 8, 103, '2026-12-05', 'ENROLLED'),
(15, 9, 104, '2026-12-05', 'ENROLLED');

INSERT INTO Payment VALUES
(1, 1, 10000, '2026-12-01', 'SUCCESS'),
(2, 2, 8000, '2026-12-01', 'SUCCESS'),
(3, 3, 10000, '2026-12-01', 'SUCCESS'),
(4, 4, 15000, NULL, 'PENDING'),
(5, 5, 10000, '2026-12-02', 'SUCCESS'),
(6, 6, 8000, '2026-12-02', 'FAILED'),
(7, 7, 15000, '2026-12-03', 'SUCCESS'),
(8, 8, 25000, NULL, 'PENDING'),
(9, 9, 10000, '2026-12-03', 'SUCCESS'),
(10, 10, 8000, '2026-12-04', 'SUCCESS'),
(11, 11, 4000, '2026-12-04', 'SUCCESS'),
(12, 12, 10000, '2026-12-04', 'SUCCESS'),
(13, 13, 8000, NULL, 'PENDING'),
(14, 14, 15000, '2026-12-05', 'SUCCESS'),
(15, 15, 25000, '2026-12-05', 'SUCCESS');

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;

-- Task 3: Retrieve students belonging to a particular department using WHERE
SELECT *
FROM Student
WHERE department = 'ECE';

-- Task 4: Display courses with fees between ₹5,000 and ₹20,000
SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- Task 5: Retrieve students enrolled in multiple courses using INNER JOIN
SELECT s.student_id,
       s.student_name,
       COUNT(DISTINCT e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(DISTINCT e.course_id) > 1;


-- Task 6: Display all students including those without enrollment using LEFT JOIN
SELECT s.student_id,
       s.student_name,
       e.course_id,
       e.status
FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id;

-- Task 7: Generate course-wise enrollment report using GROUP BY and COUNT()
SELECT c.course_id,
       c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

-- Task 8: Display courses having more than three enrollments using HAVING
SELECT c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- Task 9: Calculate total revenue from successful payments
SELECT SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';

-- Task 10: Create a VIEW
CREATE VIEW StudentCoursePaymentView AS
SELECT s.student_name,
       c.course_name,
       e.enrollment_date,
       p.payment_status
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
LEFT JOIN Payment p
ON e.enrollment_id = p.enrollment_id;

SELECT * FROM StudentCoursePaymentView;

-- Task 11: Create an INDEX
CREATE INDEX idx_student_enrollment
ON Enrollment(student_id);

SHOW INDEX FROM Enrollment;

-- Task 12: Demonstrate transactions using COMMIT
START TRANSACTION;

UPDATE Payment
SET payment_status = 'SUCCESS',
    payment_date = CURRENT_DATE()
WHERE payment_id = 4;

COMMIT;

SELECT *
FROM Payment
WHERE payment_id = 4;

-- B. Transaction using ROLLBACK
START TRANSACTION;

UPDATE Payment
SET payment_status = 'SUCCESS',
    payment_date = CURRENT_DATE()
WHERE payment_id = 8;

SELECT *
FROM Payment
WHERE payment_id = 8;

ROLLBACK;

SELECT *
FROM Payment
WHERE payment_id = 8;

-- Task 13: Identify students who enrolled but have not completed payment
SELECT s.student_id,
       s.student_name,
       c.course_name,
       e.enrollment_id
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
WHERE NOT EXISTS (
    SELECT 1
    FROM Payment p
    WHERE p.enrollment_id = e.enrollment_id
    AND p.payment_status = 'SUCCESS'
)
AND e.status <> 'CANCELLED';