-- Day 20: Joins and Aggregations
-- E-Commerce Sample Database

CREATE DATABASE IF NOT EXISTS ecommerce_day20;
USE ecommerce_day20;

CREATE TABLE Customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE Categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(50)
);

CREATE TABLE Suppliers (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(100)
);

CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category_id INT,
    supplier_id INT,
    price DECIMAL(10,2),
    FOREIGN KEY (category_id)
        REFERENCES Categories(category_id),
    FOREIGN KEY (supplier_id)
        REFERENCES Suppliers(supplier_id)
);

CREATE TABLE Orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    product_id INT,
    quantity INT,
    FOREIGN KEY (customer_id)
        REFERENCES Customers(customer_id),
    FOREIGN KEY (product_id)
        REFERENCES Products(product_id)
);

CREATE TABLE Employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    manager_id INT,
    FOREIGN KEY (manager_id)
        REFERENCES Employees(employee_id)
);

INSERT INTO Customers VALUES
(1, 'Arun', 'Chennai'),
(2, 'Priya', 'Coimbatore'),
(3, 'Rahul', 'Erode'),
(4, 'Divya', 'Salem'),
(5, 'Kumar', 'Madurai');

INSERT INTO Categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books');

INSERT INTO Suppliers VALUES
(1, 'Tech Solutions'),
(2, 'Fashion Hub'),
(3, 'Book World'),
(4, 'Global Suppliers');

INSERT INTO Products VALUES
(101, 'Laptop', 1, 1, 50000),
(102, 'Mobile', 1, 1, 20000),
(103, 'Shirt', 2, 2, 1000),
(104, 'Java Book', 3, 3, 500),
(105, 'SQL Book', 3, NULL, 600);

INSERT INTO Orders VALUES
(1001, 1, 101, 1),
(1002, 1, 103, 2),
(1003, 2, 102, 1),
(1004, 3, 104, 3),
(1005, 4, 103, 2),
(1006, 2, 104, 2);

INSERT INTO Employees VALUES
(1, 'Ravi', NULL),
(2, 'Anitha', 1),
(3, 'Suresh', 1),
(4, 'Meena', 2),
(5, 'Karthik', 2);

-- Query 1: Display customers and their orders
-- INNER JOIN

SELECT c.customer_name,
       o.order_id,
       o.quantity
FROM Customers c
INNER JOIN Orders o
ON c.customer_id = o.customer_id;


-- Query 2: Display all customers and their orders
-- LEFT JOIN

SELECT c.customer_name,
       o.order_id
FROM Customers c
LEFT JOIN Orders o
ON c.customer_id = o.customer_id;


-- Query 3: Find customers with no orders
-- LEFT JOIN + IS NULL

SELECT c.customer_id,
       c.customer_name
FROM Customers c
LEFT JOIN Orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


-- Query 4: Display all products including
-- products that have not been ordered
-- RIGHT JOIN

SELECT p.product_name,
       o.order_id
FROM Orders o
RIGHT JOIN Products p
ON o.product_id = p.product_id;


-- Query 5: Calculate total orders per customer
-- GROUP BY + COUNT

SELECT c.customer_id,
       c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM Customers c
LEFT JOIN Orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;


-- Query 6: Calculate total revenue per category
-- JOIN + GROUP BY + SUM

SELECT c.category_name,
       SUM(p.price * o.quantity) AS total_revenue
FROM Categories c
INNER JOIN Products p
ON c.category_id = p.category_id
INNER JOIN Orders o
ON p.product_id = o.product_id
GROUP BY c.category_id, c.category_name;


-- Query 7: Find categories with average
-- order value greater than 1000
-- GROUP BY + AVG + HAVING

SELECT c.category_name,
       AVG(p.price * o.quantity) AS avg_order_value
FROM Categories c
INNER JOIN Products p
ON c.category_id = p.category_id
INNER JOIN Orders o
ON p.product_id = o.product_id
GROUP BY c.category_id, c.category_name
HAVING AVG(p.price * o.quantity) > 1000;


-- Query 8: Display employee and manager pairs
-- SELF JOIN

SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM Employees e
LEFT JOIN Employees m
ON e.manager_id = m.employee_id;


-- Query 9: Display full list of products and suppliers
-- FULL OUTER JOIN using UNION in MySQL

SELECT p.product_id,
       p.product_name,
       s.supplier_id,
       s.supplier_name
FROM Products p
LEFT JOIN Suppliers s
ON p.supplier_id = s.supplier_id

UNION

SELECT p.product_id,
       p.product_name,
       s.supplier_id,
       s.supplier_name
FROM Products p
RIGHT JOIN Suppliers s
ON p.supplier_id = s.supplier_id;


-- Query 10: Difference between COUNT(*) and COUNT(column)

SELECT COUNT(*) AS total_rows,
       COUNT(o.order_id) AS total_orders
FROM Customers c
LEFT JOIN Orders o
ON c.customer_id = o.customer_id;