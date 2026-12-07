
# Day 19 - CRUD Operations (MySQL)

## Objective
To understand and practise CRUD operations using MySQL.

## Topics Covered
- DDL and DML commands
- MySQL data types
- CREATE DATABASE and CREATE TABLE
- INSERT single and multiple records
- UPDATE and DELETE
- SELECT with WHERE
- IN, BETWEEN, LIKE and IS NULL
- ORDER BY and LIMIT
- Transactions using COMMIT and ROLLBACK

## Database Details

Database Name: day19_crud_db

### Tables

1. departments
   - dept_id (Primary Key)
   - dept_name
   - location

2. employees
   - emp_id (Primary Key)
   - emp_name
   - email
   - salary
   - hire_date
   - dept_id (Foreign Key)
   - is_active

## Sample Data
- 5 departments
- 30 employees

## Files
- schema.sql - Creates database and tables.
- seed.sql - Inserts sample records.
- queries.sql - Contains CRUD and filtering queries.

## Screenshots
Screenshots of database creation, inserted records,
filtering, sorting and transaction operations are
available in the screenshots folder.

## Execution Order
1. Execute schema.sql
2. Execute seed.sql
3. Execute queries.sql

## Expected Result
Successfully create the database, insert sample records,
and execute CRUD, filtering, sorting and transaction
operations.
