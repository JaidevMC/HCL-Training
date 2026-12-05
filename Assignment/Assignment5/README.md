# Assignment 5 – SQL and Database

## Objective

To design a relational database and perform SQL operations, joins, aggregate functions and transaction management.

## Technologies Used

- MySQL
- MySQL Workbench
- Visual Studio Code
- Git and GitHub

## Database Design

| Table | Primary Key | Foreign Key |
|---|---|---|
| Student | student_id | None |
| Course | course_id | None |
| Enrollment | enrollment_id | student_id, course_id |

The Enrollment table establishes a many-to-many relationship between Student and Course.

## Schema Diagram

![Schema Diagram](schema-diagram.png)

## SQL Operations Implemented

- Created three relational tables.
- Inserted 10 student records, 5 course records and 10 enrollment records.
- Implemented WHERE, IN, BETWEEN and LIKE.
- Performed INNER JOIN and LEFT JOIN.
- Generated course-wise reports using GROUP BY, HAVING, COUNT and AVG.
- Demonstrated COMMIT and ROLLBACK.

## Normalization

Normalization reduces data redundancy and improves data integrity.

- **1NF:** Each column contains atomic values.
- **2NF:** Every non-key attribute depends on the entire candidate key.
- **3NF:** No transitive dependencies exist between non-key attributes.

Student, Course and Enrollment information is stored separately to reduce duplication and maintain consistency.

## Transaction Behavior

### COMMIT

COMMIT permanently saves transaction changes. The course fee was updated to 5500 and committed successfully.

### ROLLBACK

ROLLBACK cancels uncommitted changes. The course fee was temporarily updated to 9000 and restored to 5500 after rollback.

## Query Outputs

All query execution screenshots are available in the screenshots folder.

## Conclusion

Successfully implemented relational database design, SQL queries, joins, aggregate functions, normalization and transaction management.