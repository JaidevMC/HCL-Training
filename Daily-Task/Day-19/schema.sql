-- Create Database

CREATE DATABASE day19_crud_db;

USE day19_crud_db;

-- Create Departments Table

CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL,
    location VARCHAR(50)
);

-- Create Employees Table

CREATE TABLE employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2),
    hire_date DATE,
    dept_id INT,
    is_active BOOLEAN DEFAULT TRUE,

    FOREIGN KEY (dept_id)
    REFERENCES departments(dept_id)
);
