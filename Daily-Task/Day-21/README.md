# Day 21 – Views, Indexing & Constraints

## Objective

To maintain data integrity, improve query performance and simplify reporting in the Library Management System using MySQL.

## Topics Covered

- PRIMARY KEY and FOREIGN KEY
- UNIQUE, CHECK, NOT NULL and DEFAULT constraints
- B-tree and composite indexes
- EXPLAIN query execution plan
- Reporting views
- ON DELETE CASCADE

## Constraints

| Constraint | Purpose |
|---|---|
| PRIMARY KEY | Uniquely identifies each record |
| FOREIGN KEY | Maintains relationships between tables |
| UNIQUE | Prevents duplicate ISBN and email values |
| CHECK | Validates quantity, status and borrowing dates |
| NOT NULL | Prevents missing mandatory values |
| DEFAULT | Provides default quantity and borrowing status |

## Indexes

| Index | Columns | Purpose |
|---|---|---|
| idx_member_status | member_id, status | Improves member-wise borrowing searches |
| idx_book_title | title | Improves book title searches |

EXPLAIN is used to compare query execution plans before and after creating indexes.

## Reporting View

The `borrowing_report` view combines data from the `book`, `member` and `borrowings` tables to display borrowing details.

## Cascading Delete

ON DELETE CASCADE is demonstrated using separate sample tables to avoid affecting existing library records.

## Files

| File | Description |
|---|---|
| constraints.sql | SQL queries for constraints, indexes, views and testing |
| screenshots/ | EXPLAIN before and after indexing |

## Learning Outcome

- Understood how constraints maintain data integrity.
- Learned to create and justify database indexes.
- Analysed query execution plans using EXPLAIN.
- Created a reporting view using multiple tables.
- Understood cascading deletion and referential integrity.