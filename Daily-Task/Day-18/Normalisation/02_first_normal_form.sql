
USE college_registration;

CREATE TABLE registrations_1nf (
    student_id INT,
    student_name VARCHAR(100),
    course_name VARCHAR(100),
    faculty_name VARCHAR(100),
    fees DECIMAL(10,2),
    PRIMARY KEY (student_id, course_name)
);

INSERT INTO registrations_1nf VALUES
(101, 'Arun', 'Java', 'Ravi', 5000),
(101, 'Arun', 'Python', 'Kumar', 4000),
(102, 'Kumar', 'Java', 'Ravi', 5000),
(103, 'Ravi', 'Python', 'Kumar', 4000),
(103, 'Ravi', 'DBMS', 'Smith', 3000);

SELECT * FROM registrations_1nf;
