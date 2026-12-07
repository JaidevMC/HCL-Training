
USE day19_crud_db;

-- Insert Departments

INSERT INTO departments (dept_name, location)
VALUES
('IT', 'Chennai'),
('HR', 'Coimbatore'),
('Finance', 'Bangalore'),
('Marketing', 'Chennai'),
('Sales', 'Madurai');

-- Insert Employees

INSERT INTO employees
(emp_name, email, salary, hire_date, dept_id, is_active)
VALUES
('Arun', 'arun@gmail.com', 45000, '2023-01-10', 1, TRUE),
('Ajay', 'ajay@gmail.com', 55000, '2022-05-15', 1, TRUE),
('Anitha', 'anitha@gmail.com', 60000, '2021-03-20', 2, TRUE),
('Bala', 'bala@gmail.com', 35000, '2024-02-11', 2, TRUE),
('Bharath', 'bharath@gmail.com', 40000, '2023-07-25', 3, TRUE),
('Charan', 'charan@gmail.com', 65000, '2020-08-14', 1, TRUE),
('Deepa', 'deepa@gmail.com', 50000, '2022-11-09', 4, TRUE),
('Divya', 'divya@gmail.com', 48000, '2023-04-18', 4, TRUE),
('Eswar', 'eswar@gmail.com', 30000, '2024-06-01', 5, TRUE),
('Farhan', 'farhan@gmail.com', 70000, '2020-01-05', 1, TRUE),
('Gokul', 'gokul@gmail.com', 42000, '2023-09-12', 3, TRUE),
('Hari', 'hari@gmail.com', 38000, '2024-01-22', 5, TRUE),
('Isha', 'isha@gmail.com', 58000, '2021-12-10', 2, TRUE),
('Jeeva', 'jeeva@gmail.com', 32000, '2024-03-15', 5, TRUE),
('Karthik', 'karthik@gmail.com', 75000, '2019-07-19', 1, TRUE),
('Kavya', 'kavya@gmail.com', 52000, '2022-08-30', 4, TRUE),
('Lokesh', 'lokesh@gmail.com', 46000, '2023-02-14', 3, TRUE),
('Manoj', 'manoj@gmail.com', 39000, '2024-05-20', 5, TRUE),
('Naveen', 'naveen@gmail.com', 62000, '2021-06-17', 1, TRUE),
('Priya', 'priya@gmail.com', 56000, '2022-09-08', 2, TRUE),
('Rahul', 'rahul@gmail.com', 44000, '2023-10-21', 3, TRUE),
('Ravi', 'ravi@gmail.com', 36000, '2024-04-12', 5, TRUE),
('Sanjay', 'sanjay@gmail.com', 68000, '2020-10-25', 1, TRUE),
('Sneha', 'sneha@gmail.com', 54000, '2022-12-05', 4, TRUE),
('Tarun', 'tarun@gmail.com', 41000, '2023-05-16', 3, TRUE),
('Uma', 'uma@gmail.com', 47000, '2023-08-11', 2, TRUE),
('Vijay', 'vijay@gmail.com', 33000, '2024-07-01', 5, TRUE),
('Varun', 'varun@gmail.com', 59000, '2021-04-09', 1, TRUE),
('Yamini', 'yamini@gmail.com', 51000, '2022-06-23', 4, TRUE),
('Zara', 'zara@gmail.com', 43000, '2023-11-13', 3, TRUE);