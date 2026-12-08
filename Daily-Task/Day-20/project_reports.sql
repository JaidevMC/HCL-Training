USE library_db;

SELECT * FROM book;

-- Report 1: Total book titles and copies per category
-- GROUP BY, COUNT, SUM

SELECT category,
       COUNT(id) AS total_titles,
       SUM(quantity) AS total_copies
FROM book
GROUP BY category;


-- Report 2: Authors with more than one book record
-- GROUP BY, COUNT, HAVING

SELECT author,
       COUNT(id) AS total_titles,
       SUM(quantity) AS total_copies
FROM book
GROUP BY author
HAVING COUNT(id) > 1;


-- Report 3: Categories with average stock greater than 5
-- GROUP BY, AVG, HAVING

SELECT category,
       AVG(quantity) AS average_quantity
FROM book
GROUP BY category
HAVING AVG(quantity) > 5;


-- Report 4: Find books belonging to the same category SELF JOIN

SELECT b1.title AS book_title,
       b2.title AS related_book,
       b1.category
FROM book b1
INNER JOIN book b2
ON b1.category = b2.category
AND b1.id < b2.id;


-- Report 5: Count related books for each book
-- LEFT SELF JOIN, GROUP BY, COUNT, HAVING

SELECT b1.id,
       b1.title,
       b1.category,
       COUNT(b2.id) AS related_books
FROM book b1
LEFT JOIN book b2
ON b1.category = b2.category
AND b1.id <> b2.id
GROUP BY b1.id, b1.title, b1.category
HAVING COUNT(b2.id) > 0
ORDER BY related_books DESC;
