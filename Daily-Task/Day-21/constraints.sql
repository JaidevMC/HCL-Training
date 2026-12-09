-- Library Management System
USE library_db;

UPDATE book
SET isbn = '0132350882'
WHERE id = 8;

ALTER TABLE book
ADD CONSTRAINT uq_isbn UNIQUE (isbn);

ALTER TABLE book
ADD CONSTRAINT chk_quantity CHECK (quantity >= 0);

ALTER TABLE book
MODIFY title VARCHAR(255) NOT NULL;

ALTER TABLE book
ALTER COLUMN quantity SET DEFAULT 0;

ALTER TABLE member
ADD CONSTRAINT uq_email UNIQUE (email);

ALTER TABLE member
MODIFY name VARCHAR(255) NOT NULL;

ALTER TABLE borrowings
ADD CONSTRAINT chk_status
CHECK (status IN ('BORROWED', 'RETURNED'));

ALTER TABLE borrowings
ADD CONSTRAINT chk_due_date
CHECK (due_date >= issue_date);

ALTER TABLE borrowings
ADD CONSTRAINT chk_return_date
CHECK (return_date IS NULL OR return_date >= issue_date);

ALTER TABLE borrowings
ADD CONSTRAINT chk_return_status
CHECK (
    (status = 'BORROWED' AND return_date IS NULL)
    OR
    (status = 'RETURNED' AND return_date IS NOT NULL)
);

ALTER TABLE borrowings
ALTER COLUMN status SET DEFAULT 'BORROWED';

-- 2. TEST CONSTRAINTS

START TRANSACTION;

-- PRIMARY KEY
UPDATE book SET id = 2 WHERE id = 8;

-- FOREIGN KEY
UPDATE borrowings SET book_id = 99999 WHERE id = 4;

-- UNIQUE
UPDATE book SET isbn = '1982134488' WHERE id = 8;

-- CHECK
UPDATE book SET quantity = -5 WHERE id = 2;

-- NOT NULL
UPDATE book SET title = NULL WHERE id = 2;

-- Invalid status
UPDATE borrowings SET status = 'INVALID' WHERE id = 4;

-- Invalid due date
UPDATE borrowings SET due_date = '2020-01-01' WHERE id = 4;

-- Invalid return date
UPDATE borrowings SET return_date = '2020-01-01' WHERE id = 1;

-- Invalid return status
UPDATE borrowings SET status = 'RETURNED' WHERE id = 4;

ROLLBACK;


-- DEFAULT test

START TRANSACTION;

UPDATE book SET quantity = DEFAULT WHERE id = 2;

SELECT * FROM book WHERE id = 2;

ROLLBACK;


-- 3. EXPLAIN BEFORE INDEXING

EXPLAIN SELECT * FROM borrowings
WHERE member_id = 3 AND status = 'BORROWED';

EXPLAIN SELECT * FROM book
WHERE title = 'Clean code';

-- 4. CREATE INDEXES

-- Composite index for member-wise borrowing searches
CREATE INDEX idx_member_status
ON borrowings(member_id, status);

-- Index for book title searches
CREATE INDEX idx_book_title
ON book(title);


-- 5. EXPLAIN AFTER INDEXING

EXPLAIN SELECT * FROM borrowings
WHERE member_id = 3 AND status = 'BORROWED';

EXPLAIN SELECT * FROM book
WHERE title = 'Clean code';

-- 6. REPORTING VIEW

CREATE OR REPLACE VIEW borrowing_report AS
SELECT
    br.id AS borrowing_id,
    m.name AS member_name,
    b.title AS book_title,
    br.issue_date,
    br.due_date,
    br.return_date,
    br.status
FROM borrowings br
JOIN book b ON br.book_id = b.id
JOIN member m ON br.member_id = m.id;

SELECT * FROM borrowing_report;

-- 7. CASCADING DELETE TEST

CREATE TABLE demo_parent (
    id INT PRIMARY KEY
);

CREATE TABLE demo_child (
    id INT PRIMARY KEY,
    parent_id INT,
    FOREIGN KEY (parent_id)
    REFERENCES demo_parent(id)
    ON DELETE CASCADE
);

INSERT INTO demo_parent VALUES (1);

INSERT INTO demo_child VALUES (101, 1);

-- Before deletion
SELECT * FROM demo_child;

DELETE FROM demo_parent WHERE id = 1;

-- After deletion
SELECT * FROM demo_child;

-- Remove demonstration tables
DROP TABLE demo_child;
DROP TABLE demo_parent;