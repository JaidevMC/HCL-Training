# Assignment 1 – Functional Interfaces in Java

## Objective

To implement functional programming in Java using Predicate, Function, Consumer, lambda expressions and Stream API to process student information.

## Problem Statement

Create a Student record containing student ID, name and marks. Store ten students in a collection, filter students who scored 50 or above, convert their details into display strings and print the results.

## Functional Interfaces Used

### 1. Predicate

Predicate accepts an input and returns a Boolean value. In this assignment, it checks whether a student has scored 50 or above.

Method: `test()`

### 2. Function

Function accepts an input and returns a transformed output. It converts each student object into a readable string containing student ID, name and marks.

Method: `apply()`

### 3. Consumer

Consumer accepts an input and performs an operation without returning any value. It is used to print the details of passed students.

Method: `accept()`

## Lambda Expressions

Lambda expressions provide a concise way to implement functional interfaces without creating separate implementation classes.

## Result

- Total students: 10
- Passed students: 7
- Failed students: 3
- Passing mark: 50

## Technologies Used

- Java 21
- Visual Studio Code
- Git and GitHub

## How to Run

Compile the Java files:

`javac Student.java Assignment1.java`

Execute the program:

`java Assignment1`

## Conclusion

This assignment demonstrates the use of functional interfaces, lambda expressions and Stream API in Java. These features simplify collection processing, reduce unnecessary code and improve readability and maintainability.