
CREATE DATABASE college_registration;
USE college_registration;

CREATE TABLE college_registrations (
    student_id INT,
    student_name VARCHAR(100),
    course_details VARCHAR(200),
    faculty_details VARCHAR(200),
    fees_details VARCHAR(100)
);

INSERT INTO college_registrations VALUES
(101, 'Arun', 'Java, Python', 'Ravi, Kumar', '5000, 4000'),
(102, 'Kumar', 'Java', 'Ravi', '5000'),
(103, 'Ravi', 'Python, DBMS', 'Kumar, Smith', '4000, 3000');

SELECT * FROM college_registrations;
