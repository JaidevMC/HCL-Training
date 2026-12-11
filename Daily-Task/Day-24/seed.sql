USE library_assessment_db;

-- Insert 10 books

INSERT INTO books
(id, title, author, isbn, category,
 total_copies, available_copies)
VALUES
(1, 'Core Java', 'Cay Horstmann', 'ISBN001', 'Programming', 5, 3),
(2, 'Python Basics', 'Mark Lutz', 'ISBN002', 'Programming', 4, 3),
(3, 'MySQL', 'Paul DuBois', 'ISBN003', 'Database', 3, 2),
(4, 'Computer Networks', 'Tanenbaum', 'ISBN004', 'Networking', 4, 4),
(5, 'Operating Systems', 'Silberschatz', 'ISBN005', 'Systems', 5, 4),
(6, 'Spring Boot', 'Craig Walls', 'ISBN006', 'Programming', 3, 3),
(7, 'Data Structures', 'Narasimha', 'ISBN007', 'Programming', 4, 4),
(8, 'Oracle SQL', 'Jason Price', 'ISBN008', 'Database', 3, 3),
(9, 'Digital Electronics', 'Morris Mano', 'ISBN009', 'Electronics', 2, 2),
(10, 'Microprocessors', 'Ramesh', 'ISBN010', 'Electronics', 3, 3);


-- Insert 10 members

INSERT INTO members
(id, name, email, phone, membership_date)
VALUES
(1, 'Arun', 'arun@example.com', '9000000001', '2026-11-01'),
(2, 'Ravi', 'ravi@example.com', '9000000002', '2026-11-02'),
(3, 'Priya', 'priya@example.com', '9000000003', '2026-11-03'),
(4, 'Kumar', 'kumar@example.com', '9000000004', '2026-11-04'),
(5, 'Divya', 'divya@example.com', '9000000005', '2026-11-05'),
(6, 'Sneha', 'sneha@example.com', '9000000006', '2026-11-06'),
(7, 'Karthik', 'karthik@example.com', '9000000007', '2026-11-07'),
(8, 'Vijay', 'vijay@example.com', '9000000008', '2026-11-08'),
(9, 'Meena', 'meena@example.com', '9000000009', '2026-11-09'),
(10, 'Rahul', 'rahul@example.com', '9000000010', '2026-11-10');


-- Insert borrowing records

INSERT INTO borrowings
(id, book_id, member_id, borrow_date,
 due_date, return_date, status)
VALUES
(1, 1, 1, '2026-12-01', '2026-12-15', NULL, 'BORROWED'),
(2, 2, 1, '2026-12-02', '2026-12-16', NULL, 'BORROWED'),
(3, 3, 2, '2026-11-20', '2026-12-04', NULL, 'BORROWED'),
(4, 4, 3, '2026-11-21', '2026-12-05', '2026-12-01', 'RETURNED'),
(5, 5, 4, '2026-12-01', '2026-12-15', NULL, 'BORROWED'),
(6, 1, 5, '2026-11-22', '2026-12-06', NULL, 'BORROWED'),
(7, 6, 2, '2026-11-15', '2026-11-29', '2026-11-25', 'RETURNED'),
(8, 7, 3, '2026-11-16', '2026-11-30', '2026-11-28', 'RETURNED');


-- Insert reservation records

INSERT INTO reservations
(id, book_id, member_id, reservation_date, status)
VALUES
(1, 1, 6, '2026-12-05', 'PENDING'),
(2, 3, 7, '2026-12-06', 'PENDING'),
(3, 2, 8, '2026-12-07', 'CANCELLED'),
(4, 5, 9, '2026-12-08', 'COMPLETED'),
(5, 1, 10, '2026-12-09', 'PENDING');


-- Verify inserted records

SELECT * FROM books;
SELECT * FROM members;
SELECT * FROM borrowings;
SELECT * FROM reservations;