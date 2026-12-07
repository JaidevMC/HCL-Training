
USE day19_crud_db;

-- 1. Display all employees
SELECT * FROM employees;

-- 2. Display all departments
SELECT * FROM departments;

-- 3. Display employee names and salaries
SELECT emp_name, salary
FROM employees;

-- 4. Employees earning more than 50000
SELECT *
FROM employees
WHERE salary > 50000;

-- 5. Employees earning between 40000 and 60000
SELECT *
FROM employees
WHERE salary BETWEEN 40000 AND 60000;

-- 6. Employees whose names start with A
SELECT *
FROM employees
WHERE emp_name LIKE 'A%';

-- 7. Employees belonging to IT and HR
SELECT *
FROM employees
WHERE dept_id IN (1, 2);

-- 8. Sort employees by salary (highest first)
SELECT *
FROM employees
ORDER BY salary DESC;

-- 9. Display top 5 highest-paid employees
SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 5;

-- 10. Employees hired after 2023-01-01
SELECT *
FROM employees
WHERE hire_date > '2023-01-01';

-- 11. Display active employees
SELECT *
FROM employees
WHERE is_active = TRUE;

-- 12. Display employees with missing email
SELECT *
FROM employees
WHERE email IS NULL;
