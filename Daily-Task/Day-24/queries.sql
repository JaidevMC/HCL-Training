USE library_assessment_db;

-- Task 1: Display all available books
SELECT id, title, author, available_copies
FROM books
WHERE available_copies > 0
ORDER BY title;

-- Task 2: Display borrowing details with book and member names
SELECT br.id AS borrowing_id,
       b.title,
       m.name AS member_name,
       br.borrow_date,
       br.due_date,
       br.status
FROM borrowings br
INNER JOIN books b
ON br.book_id = b.id
INNER JOIN members m
ON br.member_id = m.id;

-- Task 3: Display all books with their borrowing count
SELECT b.id,
       b.title,
       COUNT(br.id) AS total_borrowings
FROM books b
LEFT JOIN borrowings br
ON b.id = br.book_id
GROUP BY b.id, b.title
ORDER BY b.id;

-- Task 4: Find members who borrowed more than one book
SELECT m.id,
       m.name,
       COUNT(br.id) AS total_borrowings
FROM members m
INNER JOIN borrowings br
ON m.id = br.member_id
GROUP BY m.id, m.name
HAVING COUNT(br.id) > 1;

-- Task 5: Find overdue books that have not been returned
SELECT b.title,
       m.name,
       br.due_date,
       DATEDIFF('2026-12-11', br.due_date)
           AS overdue_days
FROM borrowings br
INNER JOIN books b
ON br.book_id = b.id
INNER JOIN members m
ON br.member_id = m.id
WHERE br.status = 'BORROWED'
AND br.due_date < '2026-12-11';

-- Task 6: Generate a category-wise inventory report
SELECT category,
       COUNT(*) AS total_titles,
       SUM(total_copies) AS total_books,
       SUM(available_copies) AS available_books,
       AVG(total_copies) AS average_copies
FROM books
GROUP BY category;

-- Task 7: Find members who have never borrowed a book
SELECT m.id,
       m.name,
       m.email
FROM members m
LEFT JOIN borrowings br
ON m.id = br.member_id
WHERE br.id IS NULL;

-- Task 8: Display the most borrowed book
SELECT b.id,
       b.title,
       COUNT(br.id) AS borrowing_count
FROM books b
INNER JOIN borrowings br
ON b.id = br.book_id
GROUP BY b.id, b.title
ORDER BY borrowing_count DESC, b.id
LIMIT 1;

-- Task 9: Display pending reservation details
SELECT r.id AS reservation_id,
       b.title,
       m.name AS member_name,
       r.reservation_date,
       r.status
FROM reservations r
INNER JOIN books b
ON r.book_id = b.id
INNER JOIN members m
ON r.member_id = m.id
WHERE r.status = 'PENDING';

-- Task 10: Demonstrate transactions using COMMIT and ROLLBACK
-- A. Successful book borrowing using COMMIT
START TRANSACTION;

UPDATE books
SET available_copies = available_copies - 1
WHERE id = 1
AND available_copies > 0;

INSERT INTO borrowings
(book_id, member_id, borrow_date, due_date, status)
SELECT 1, 6, '2026-12-11', '2026-12-25', 'BORROWED'
WHERE ROW_COUNT() = 1;

COMMIT;

SELECT * FROM books WHERE id = 1;

SELECT * FROM borrowings WHERE member_id = 6;

-- B. Cancel a transaction using ROLLBACK
START TRANSACTION;

UPDATE books
SET available_copies = available_copies - 1
WHERE id = 2
AND available_copies > 0;

INSERT INTO borrowings
(book_id, member_id, borrow_date, due_date, status)
SELECT 2, 7, '2026-12-11', '2026-12-25', 'BORROWED'
WHERE ROW_COUNT() = 1;

ROLLBACK;

SELECT * FROM books WHERE id = 2;

SELECT * FROM borrowings WHERE member_id = 7;