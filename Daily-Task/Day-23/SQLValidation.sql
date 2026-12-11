CREATE DATABASE IF NOT EXISTS ai_validation_db;

USE ai_validation_db;

-- Create tables

CREATE TABLE books (
    id INT PRIMARY KEY,
    title VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2)
);

CREATE TABLE members (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE borrowings (
    id INT PRIMARY KEY,
    book_id INT,
    member_id INT,
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (member_id) REFERENCES members(id)
);

-- Insert test data

INSERT INTO books VALUES
(1, 'Core Java', 'Programming', 500),
(2, 'Python', 'Programming', 400),
(3, 'MySQL', 'Database', 350),
(4, 'Oracle', 'Database', 600),
(5, 'Networking', 'Networking', 300);

INSERT INTO members VALUES
(1, 'Arun'),
(2, 'Ravi'),
(3, 'Priya');

INSERT INTO borrowings VALUES
(101, 1, 1),
(102, 2, 1),
(103, 3, 2),
(104, 1, 3);


-- Task 1: Display all books with borrowing count
-- Including books that have never been borrowed

SELECT b.id,
       b.title,
       COUNT(br.id) AS borrowing_count
FROM books b
LEFT JOIN borrowings br
ON b.id = br.book_id
GROUP BY b.id, b.title
ORDER BY b.id;


-- Task 2: Members with more than one borrowing

SELECT m.id,
       m.name,
       COUNT(br.id) AS total_borrowings
FROM members m
INNER JOIN borrowings br
ON m.id = br.member_id
GROUP BY m.id, m.name
HAVING COUNT(br.id) > 1;


-- Task 3: Category-wise book count

SELECT category,
       COUNT(*) AS total_books
FROM books
GROUP BY category;