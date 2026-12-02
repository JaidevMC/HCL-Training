# Assignment 2 – Modern Java (8–21)

## Objective

To demonstrate modern Java features such as Stream API, Optional, records, text blocks and switch expressions using student performance data.

## Problem Statement

Develop a Java program to calculate the number of passed students, highest mark and average mark. Implement a safe student search using Optional and generate a student performance report using text blocks and switch expressions.

## Functional Interfaces Used

- **Predicate:** Checks whether a student has passed and filters students based on their ID.
- **ToIntFunction:** Extracts integer marks from student objects using the Student::marks method reference.
- **Function:** Converts the student search result into a readable string.
- **Consumer:** Prints student names, marks and grades.

## Stream Operations Used

| Operation | Type | Description |
|---|---|---|
| stream() | Stream creation | Creates a stream from the student collection |
| filter() | Intermediate | Filters students based on a condition |
| mapToInt() | Intermediate | Extracts student marks |
| count() | Terminal | Counts passed students |
| max() | Terminal | Finds the highest mark |
| average() | Terminal | Calculates the average mark |
| findFirst() | Terminal | Finds the first matching student |

## Optional

Optional safely handles search results that may or may not contain a student. The map() and orElse() methods display student information or a suitable message when no student is found.

## Text Blocks

Text blocks allow multiline strings to be written using triple quotation marks. They are used to generate a readable student performance report.

## Switch Expression

A switch expression maps student marks to grades.

| Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| Below 50 | F |

## Result

- Total students: 10
- Passed students: 7
- Failed students: 3
- Highest mark: 95
- Average mark: 67.60

## Technologies Used

- Java 21
- Visual Studio Code
- Git and GitHub

## How to Run

Compile: `javac -d out Student.java Assignment2.java`

Execute: `java -cp out Assignment2`

## Conclusion

This assignment demonstrates how modern Java features simplify data processing, safely handle missing values and improve code readability and maintainability.