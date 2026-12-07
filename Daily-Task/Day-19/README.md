# Day 19 - CRUD Operations using MySQL

## Objective
To understand and practise CRUD operations (Create, Read, Update, Delete) using MySQL.

## Topics Covered

- DDL and DML commands
- MySQL data types: INT, VARCHAR, DECIMAL, DATE and BOOLEAN
- CREATE DATABASE and CREATE TABLE
- INSERT single and multiple records
- UPDATE and DELETE operations
- SELECT with WHERE condition
- Filtering using IN, BETWEEN, LIKE and IS NULL
- Sorting using ORDER BY
- Limiting records using LIMIT
- Transactions using START TRANSACTION, COMMIT and ROLLBACK

## Database Details

**Database Name:** `day19_crud_db`

### Tables Created

**1. departments**

| Column | Data Type | Constraint |
|---|---|---|
| dept_id | INT | Primary Key, Auto Increment |
| dept_name | VARCHAR(50) | NOT NULL |
| location | VARCHAR(50) | - |

**2. employees**

| Column | Data Type | Constraint |
|---|---|---|
| emp_id | INT | Primary Key, Auto Increment |
| emp_name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | UNIQUE |
| salary | DECIMAL(10,2) | - |
| hire_date | DATE | - |
| dept_id | INT | Foreign Key |
| is_active | BOOLEAN | Default TRUE |

## Sample Data

- 5 departments
- 30 employees

## SQL Operations Practised

1. Display all employees and departments.
2. Display employee names and salaries.
3. Filter employees based on salary.
4. Find employees using BETWEEN.
5. Find employees whose names start with 'A'.
6. Filter employees using IN.
7. Sort employees by salary using ORDER BY.
8. Display the top 5 highest-paid employees using LIMIT.
9. Filter employees based on hire date.
10. Display active employees.
11. Find employees with missing email using IS NULL.
12. Practise UPDATE and DELETE operations.
13. Perform transactions using COMMIT and ROLLBACK.

## File Description

- **schema.sql** - Creates the database, departments table and employees table.
- **seed.sql** - Inserts sample department and employee records.
- **queries.sql** - Contains CRUD operations, filtering, sorting and transaction queries.
- **screenshots/** - Contains screenshots of SQL execution and query results.

## Execution Order

Execute the SQL files in the following order:

1. `schema.sql`
2. `seed.sql`
3. `queries.sql`

## Transaction Practice

- **COMMIT:** Permanently saves the changes made during a transaction.
- **ROLLBACK:** Cancels uncommitted changes and restores the previous data.

## Expected Result

Successfully create the database and tables, insert sample records, execute CRUD operations, perform filtering and sorting, and practise safe database transactions.
