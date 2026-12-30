## 1. Single Responsibility Principle (SRP)

### Problem
Initially, MemberService handled three responsibilities:
- Member validation
- Database operations
- Email sending

This violated the Single Responsibility Principle because the class had multiple reasons to change.

### Refactoring
Separated the responsibilities into four classes:

- MemberValidator: Validates member information.
- MemberRepository: Handles member data storage.
- EmailService: Handles welcome email sending.
- MemberService: Coordinates the registration process.

### Result
Each class now has a single responsibility, making the code easier to maintain, test, and extend.

## 2. Strategy Design Pattern

### Objective
Implement interchangeable algorithms using a common interface.

### Implementation
Created the FineCalculationStrategy interface with two implementations:

- StudentFineStrategy: Calculates fine at Rs. 5 per overdue day.
- FacultyFineStrategy: Calculates fine at Rs. 2 per overdue day.

FineCalculator uses the strategy interface and allows changing the calculation strategy at runtime.

### Result
Different fine calculation algorithms can be selected without modifying FineCalculator.

This makes the application flexible and easier to extend.

## 3. Constructor Injection

### Objective
Use constructor injection so a service depends on an abstraction rather than a concrete implementation.

### Implementation
- NotificationService defines the notification contract.
- EmailNotification implements the notification service.
- NotificationManager receives NotificationService through its constructor.

### Result
NotificationManager does not depend directly on EmailNotification.
Different notification implementations can be supplied without changing NotificationManager.

This improves flexibility, testability, and maintainability.


## 4. Design Patterns

### 4.1 Factory Pattern
Use case: Creating different notification objects.

NotificationFactory creates EmailNotification or SmsNotification based on the requested type.

### 4.2 Adapter Pattern
Use case: Integrating an existing SMS gateway.

SmsNotificationAdapter converts the application's notification method into the legacy gateway's sendSms method.

### 4.3 Repository Pattern
Use case: Managing library book data.

BookRepository separates data access from application logic. InMemoryBookRepository simulates database storage using an ArrayList.

### 4.4 Builder Pattern
Use case: Creating library book objects with multiple fields.

LibraryBook.Builder allows objects to be constructed step by step using method chaining.

### Benefits
These patterns improve flexibility, maintainability, code organization, and reuse.


## 5. Design Rationale

### Why should we avoid unnecessary design patterns?

Design patterns help solve common software design problems. However, using patterns without an actual requirement can make code unnecessarily complicated.

Disadvantages include:

1. Increased code complexity: More classes and interfaces make the project harder to understand.
2. Difficult maintenance: Developers must understand unnecessary layers before making changes.
3. Overengineering: Simple problems become complicated solutions.
4. Increased development time: Extra abstractions require additional implementation and testing.
5. Reduced readability: The actual business logic can become difficult to identify.

### Conclusion

Design patterns should be introduced when they solve a genuine design problem. We should choose the simplest design that meets the application's requirements while keeping the code flexible and maintainable.

![alt text](image.png)