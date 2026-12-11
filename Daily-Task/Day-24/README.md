
# Day 24 - Assessment 2: SQL Checkpoint

## Objective

To demonstrate SQL and relational database concepts
using a Library Management System database.

This assessment covers database design, normalisation,
constraints, joins, aggregation and transactions.

## Technologies Used

- MySQL
- MySQL Workbench
- Visual Studio Code
- Git and GitHub

## Database Name

`library_assessment_db`

## Database Tables

| Table | Description |
|---|---|
| books | Stores book details and available copies |
| members | Stores library member information |
| borrowings | Stores borrowing and return records |
| reservations | Stores book reservation details |

## Files

| File | Description |
|---|---|
| schema.sql | Database creation, tables and constraints |
| seed.sql | Sample data insertion |
| queries.sql | SQL business queries |
| README.md | Assessment documentation |
| Screenshots/ | SQL execution outputs |

## Business Queries

| Task | Description | SQL Concepts |
|---|---|---|
| 1 | Display available books | WHERE, ORDER BY |
| 2 | Display borrowing details | INNER JOIN |
| 3 | Book-wise borrowing count | LEFT JOIN, COUNT |
| 4 | Members with multiple borrowings | GROUP BY, HAVING |
| 5 | Display overdue books | JOIN, DATEDIFF |
| 6 | Category-wise inventory report | COUNT, SUM, AVG |
| 7 | Members without borrowings | LEFT JOIN, IS NULL |
| 8 | Most borrowed book | COUNT, ORDER BY, LIMIT |
| 9 | Pending reservations | JOIN, WHERE |
| 10 | Transaction management | COMMIT, ROLLBACK |

## SQL Concepts Covered

- Database creation
- Data Definition Language (DDL)
- Data Manipulation Language (DML)
- Primary Key and Foreign Key
- UNIQUE, NOT NULL and CHECK constraints
- Database normalisation
- INNER JOIN and LEFT JOIN
- Aggregate functions
- GROUP BY and HAVING
- Transaction management
- ACID properties

## Normalisation

- 1NF: Each column contains atomic values.
- 2NF: Non-key attributes depend on the entire primary key.
- 3NF: Book and member information is stored separately
  from borrowing and reservation records to reduce
  redundancy and avoid transitive dependencies.

## Transaction Management

### COMMIT

Demonstrates successful book borrowing by reducing
the available book copies and inserting a borrowing record.

Expected result:

- Core Java available copies: 3 to 2
- Total borrowing records: 8 to 9
- Changes are permanently saved.

### ROLLBACK

Demonstrates cancellation of a borrowing transaction.

Expected result:

- Python Basics available copies remain 3.
- No new borrowing record is saved for member 7.
- Total borrowing records remain 9.

## Execution Steps

1. Open MySQL Workbench.
2. Execute schema.sql to create the database and tables.
3. Execute seed.sql to insert sample records.
4. Execute Tasks 1 to 9 in queries.sql.
5. Execute Task 10A to demonstrate COMMIT.
6. Execute Task 10B to demonstrate ROLLBACK.
7. Verify the results.

Note: Execute the setup scripts on a fresh database.
Do not execute the COMMIT transaction repeatedly,
as it creates additional borrowing records.

## Screenshots

SQL execution outputs are available in the
Screenshots folder.

## Learning Outcomes

- Designed a relational database using constraints.
- Understood database normalisation.
- Retrieved data using SQL joins.
- Generated reports using aggregate functions.
- Understood the difference between WHERE and HAVING.
- Demonstrated transaction management using COMMIT
  and ROLLBACK.

## Conclusion

This assessment demonstrates the practical application
of SQL concepts in a Library Management System,
including database design, business reports,
data integrity and transaction management.
