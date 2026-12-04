# Day 17 - Java 9 to 21 Features

## Objective

To understand and implement modern Java features introduced between Java 9 and Java 21, including records, sealed classes, switch expressions, pattern matching, text blocks and immutable collections.

## Project Name

Modern Java Features Lab

## Technologies Used

- Java 21
- Records
- Sealed Interfaces
- Switch Expressions
- Pattern Matching
- Text Blocks
- Immutable Collections
- Modern String APIs

## Description

This project demonstrates modern Java language features using a Shape and Invoice Lab.

It calculates the area of different shapes using records and sealed interfaces. It also demonstrates invoice email templates using text blocks, immutable collections and modern String methods.

## Concepts Covered

### Records

Records provide a simple way to create data carrier classes with automatically generated constructors, accessors, equals, hashCode and toString methods.

### Compact Constructors

Compact constructors validate record values before creating objects.

### Sealed Interfaces

Sealed interfaces restrict which classes are allowed to implement them using the permits keyword.

### Switch Expressions

Switch expressions return values and make code easier to read.

### Pattern Matching

Pattern matching checks an object's type and allows direct access to its variables.

### Text Blocks

Text blocks make multiline strings easier to write and maintain.

### var Keyword

The var keyword allows Java to infer the type of a local variable.

### Immutable Collections

List.of(), Set.of() and Map.of() create unmodifiable collections.

Attempting to modify these collections throws UnsupportedOperationException.

### Modern String Methods

- strip() removes leading and trailing whitespace.
- isBlank() checks whether a string is empty or contains only whitespace.
- lines() processes multiline strings.
- repeat() repeats a string a specified number of times.

## Features

- Calculate Circle, Rectangle and Triangle areas.
- Validate shape dimensions.
- Demonstrate sealed interfaces and records.
- Use switch expressions for area calculation.
- Demonstrate pattern matching with instanceof.
- Generate an invoice email using a text block.
- Create immutable lists, sets and maps.
- Handle UnsupportedOperationException.
- Demonstrate modern String methods.
- Use var for local variable type inference.
- Demonstrate book status using switch expressions.

## Library Management System Application

Modern Java features can also improve the existing Library Management System.

- Records can represent BookResponse and StudentResponse DTOs.
- Sealed interfaces can represent restricted result or status types.
- Switch expressions can handle book status.
- Text blocks can create notification templates.
- List.of() can provide predefined categories.
- String methods can clean user input.

## Conclusion

This project demonstrates how modern Java features improve code readability, safety, maintainability and simplicity.

Java records, sealed interfaces, pattern matching and immutable collections are useful for building modern Java applications.