# Day 22 – Transactions

## Objective

To understand database transactions, ACID properties, concurrency control and rollback mechanisms using MySQL and the Library Management System.

## Topics Covered

- ACID properties
- START TRANSACTION, COMMIT and ROLLBACK
- SAVEPOINT
- Autocommit
- Transaction isolation levels
- Dirty reads, non-repeatable reads and phantom reads
- Lost update problem
- SELECT FOR UPDATE

## ACID Properties

| Property | Description |
|---|---|
| Atomicity | All operations succeed or none are saved |
| Consistency | Maintains database integrity |
| Isolation | Controls concurrent transactions |
| Durability | Permanently saves committed changes |

## Bank Transfer Lab

| Operation | Description |
|---|---|
| COMMIT | Successfully transfers money between two accounts |
| ROLLBACK | Restores original balances after a failed transaction |
| SAVEPOINT | Allows partial rollback within a transaction |
| Lost Update | Demonstrates concurrent transactions overwriting updates |
| SELECT FOR UPDATE | Prevents lost updates using row-level locking |

## Expected Results

| Operation | Arun's Balance | Ravi's Balance |
|---|---:|---:|
| Initial Balance | 5000 | 3000 |
| Successful Transfer | 4500 | 3500 |
| Failed Transfer and Rollback | 4500 | 3500 |
| Lost Update | 4200 | 3500 |
| After Locking | 3700 | 3500 |

## Library Management System Implementation

The `borrow_book_transaction` stored procedure handles book borrowing using transactions.

- Locks the book record using SELECT FOR UPDATE.
- Checks the available book quantity.
- Reduces the quantity.
- Inserts a borrowing record.
- Commits the transaction on success.
- Rolls back all changes if an error occurs.

This prevents concurrent borrowing operations from reducing the available quantity below zero and maintains data consistency during failures.

## Files

| File | Description |
|---|---|
| transactions.sql | SQL queries for transactions and concurrency control |
| screenshots/ | Transaction outputs and two-session demonstrations |
| README.md | Documentation of Day 22 |

## Learning Outcomes

- Understood ACID properties and transaction management.
- Learned to use COMMIT, ROLLBACK and SAVEPOINT.
- Understood concurrency problems and isolation levels.
- Learned to prevent lost updates using SELECT FOR UPDATE.
- Applied transaction management to the Library Management System.

## Conclusion

Transactions help maintain database consistency and reliability. Row-level locking prevents conflicting updates, while rollback ensures that failed operations do not leave inconsistent data.