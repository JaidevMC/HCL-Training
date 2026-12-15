USE library_db;
SELECT CONNECTION_ID();
-- 1. BANK TRANSFER LAB

CREATE TABLE accounts (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    balance DECIMAL(10,2) NOT NULL CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT INTO accounts VALUES
(1, 'Arun', 5000),
(2, 'Ravi', 3000);

SELECT * FROM accounts;


-- 2. SUCCESSFUL TRANSFER USING COMMIT

START TRANSACTION;
UPDATE accounts
SET balance = balance - 500
WHERE id = 1;

UPDATE accounts
SET balance = balance + 500
WHERE id = 2;

COMMIT;

SELECT * FROM accounts;


-- 3. FAILED TRANSFER USING ROLLBACK

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE id = 1;

UPDATE accounts
SET balance = balance - 10000
WHERE id = 2;

ROLLBACK;

SELECT * FROM accounts;


-- 4. SAVEPOINT

START TRANSACTION;

UPDATE accounts
SET balance = balance - 200
WHERE id = 1;

SAVEPOINT transfer_point;

UPDATE accounts
SET balance = balance + 200
WHERE id = 2;

ROLLBACK TO SAVEPOINT transfer_point;

ROLLBACK;

SELECT * FROM accounts;


-- 5. LOST UPDATE DEMONSTRATION
START TRANSACTION;

SELECT balance INTO @balance1
FROM accounts WHERE id = 1;
UPDATE accounts
SET balance = @balance1 - 500
WHERE id = 1;

COMMIT;

SELECT * FROM accounts;
START TRANSACTION;

SELECT balance INTO @balance2
FROM accounts WHERE id = 1;

UPDATE accounts
SET balance = @balance1 - 500
WHERE id = 1;

COMMIT;

UPDATE accounts
SET balance = @balance2 - 300
WHERE id = 1;

COMMIT;

SELECT * FROM accounts;


-- 6. FIX LOST UPDATE USING SELECT FOR UPDATE

UPDATE accounts SET balance = 4500 WHERE id = 1;

START TRANSACTION;

SELECT balance INTO @balance1
FROM accounts
WHERE id = 1
FOR UPDATE;


START TRANSACTION;

SELECT balance INTO @balance2
FROM accounts
WHERE id = 1
FOR UPDATE;

UPDATE accounts
SET balance = @balance1 - 500
WHERE id = 1;

COMMIT;


UPDATE accounts
SET balance = @balance2 - 300
WHERE id = 1;

COMMIT;

SELECT * FROM accounts;


-- 7. LIBRARY MANAGEMENT SYSTEM TRANSACTION

DROP PROCEDURE IF EXISTS borrow_book_transaction;

DELIMITER //

CREATE PROCEDURE borrow_book_transaction(
    IN p_book_id BIGINT,
    IN p_member_id BIGINT
)
BEGIN
    DECLARE available_quantity INT DEFAULT NULL;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    SELECT quantity INTO available_quantity
    FROM book
    WHERE id = p_book_id
    FOR UPDATE;

    IF available_quantity IS NULL
       OR available_quantity <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Book not available';

    END IF;

    UPDATE book
    SET quantity = quantity - 1
    WHERE id = p_book_id;

    INSERT INTO borrowings
    (book_id, member_id, issue_date,
     due_date, return_date, status)
    VALUES
    (p_book_id, p_member_id, CURDATE(),
     DATE_ADD(CURDATE(), INTERVAL 14 DAY),
     NULL, 'BORROWED');

    COMMIT;

END //

DELIMITER ;


CALL borrow_book_transaction(11, 2);

SELECT * FROM book;
SELECT * FROM borrowings;


-- 8. LIBRARY TRANSACTION ROLLBACK

SELECT * FROM book WHERE id = 11;

CALL borrow_book_transaction(11, 99999);

-- Verify quantity remains unchanged
SELECT * FROM book WHERE id = 11;

SELECT * FROM borrowings;


-- 9. CHECK TRANSACTION SETTINGS

SELECT @@autocommit;

SELECT @@transaction_isolation;