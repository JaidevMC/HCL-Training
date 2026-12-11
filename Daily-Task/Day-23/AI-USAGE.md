
# AI Usage and Validation Log

## Day 23 - AI Integration (Modern Java + SQL)

AI Tool: GitHub Copilot

## Java Stream Correction 1

### Requirement
Retrieve books with price greater than or equal to 500.

### Prompt
Generate a Java Stream pipeline to filter books
with price greater than or equal to 500.

### Sample Incorrect AI Code

```java
books.stream()
    .filter(b -> b.price() > 500)
    .map(Book::title)
    .toList();
```

### Identified Error
The > operator excludes books priced exactly 500.

### Corrected Code

```java
books.stream()
    .filter(b -> b.price() >= 500)
    .map(Book::title)
    .toList();
```

### Expected Output
[Core Java, Oracle]

### Actual Output
Record after execution.

### Validation Status
Pending execution.


## Java Stream Correction 2

### Requirement
Count books in each category.

### Prompt
Generate a Java Stream pipeline to count books
by category.

### Sample Incorrect AI Code

```java
books.stream()
    .collect(Collectors.groupingBy(
        Book::category,
        Collectors.toList()
    ));
```

### Identified Error
Collectors.toList() returns lists of books
instead of the number of books.

### Corrected Code

```java
books.stream()
    .collect(Collectors.groupingBy(
        Book::category,
        Collectors.counting()
    ));
```

### Expected Output
Programming = 2
Database = 2
Networking = 1

### Actual Output
Record after execution.

### Validation Status
Pending execution.


## SQL Correction 1

### Requirement
Display all books with their borrowing count,
including books that have never been borrowed.

### Prompt
Generate an SQL report showing every book
and its borrowing count.

### Sample Incorrect AI Query

```sql
SELECT b.id, b.title, COUNT(br.id)
FROM books b
INNER JOIN borrowings br
ON b.id = br.book_id
GROUP BY b.id, b.title;
```

### Identified Error
INNER JOIN excludes books without borrowing records.

### Corrected Query

```sql
SELECT b.id, b.title,
       COUNT(br.id) AS borrowing_count
FROM books b
LEFT JOIN borrowings br
ON b.id = br.book_id
GROUP BY b.id, b.title;
```

### Expected Row Count
5

### Actual Row Count
Record after execution.

### Validation Status
Pending execution.


## SQL Correction 2

### Requirement
Display members with more than one borrowing.

### Prompt
Generate an SQL query to retrieve members
having more than one borrowing record.

### Sample Incorrect AI Query

```sql
SELECT m.id, m.name, COUNT(br.id)
FROM members m
JOIN borrowings br
ON m.id = br.member_id
WHERE COUNT(br.id) > 1
GROUP BY m.id, m.name;
```

### Identified Error
WHERE cannot filter aggregate results.

### Corrected Query

```sql
SELECT m.id, m.name,
       COUNT(br.id) AS total_borrowings
FROM members m
JOIN borrowings br
ON m.id = br.member_id
GROUP BY m.id, m.name
HAVING COUNT(br.id) > 1;
```

### Expected Output
Arun - 2 borrowings

### Actual Output
Record after execution.

### Validation Status
Pending execution.


## Additional Validation

| Task | Expected Result | Status |
|---|---|---|
| Java average price | 430.0 | Pending |
| SQL category count | 3 rows | Pending |

## Conclusion

AI-generated Java and SQL code must be reviewed
for correctness, readability, side effects,
collector selection, join types and aggregation.

Every generated solution must be verified using
a test dataset with known expected results.
