
# BookNest - Entity Relationship Diagram

## Entities

### Books
- book_id (PK)
- title
- author
- category
- quantity

### Members
- member_id (PK)
- member_name
- email
- phone

### Librarians
- librarian_id (PK)
- librarian_name
- email

### Borrowings
- borrowing_id (PK)
- book_id (FK)
- member_id (FK)
- librarian_id (FK)
- issue_date
- due_date
- return_date

### Reservations
- reservation_id (PK)
- book_id (FK)
- member_id (FK)
- reservation_date
- status

### Fines
- fine_id (PK)
- borrowing_id (FK)
- amount
- payment_status


## ER Diagram

```mermaid
erDiagram

    BOOKS ||--o{ BORROWINGS : has

    MEMBERS ||--o{ BORROWINGS : makes

    LIBRARIANS ||--o{ BORROWINGS : manages

    BOOKS ||--o{ RESERVATIONS : receives

    MEMBERS ||--o{ RESERVATIONS : makes

    BORROWINGS ||--o| FINES : generates
```
