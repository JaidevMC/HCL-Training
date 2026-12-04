
# Assignment 4 - Maven, IDE and Debugging

## Problem Statement

Create a Maven Java project with an external dependency,
execute Maven lifecycle phases, identify and correct a
logical defect, and analyze an exception stack trace.

## Approach

A Student Marks Calculator is developed using Java and
the standard Maven directory structure.

## Implementation

- Calculate total marks.
- Calculate average marks.
- Determine pass or fail status.
- Perform automated unit testing using JUnit.
- Identify logical defects using breakpoints.
- Analyze runtime exceptions.

## External Dependency

JUnit Jupiter 5.11.4 is used for automated unit testing
to verify the correctness of the application.

## Maven Commands

| Command | Purpose |
|---|---|
| mvn compile | Compile source code |
| mvn test | Execute unit tests |
| mvn package | Generate JAR file |

## Expected Output

| Parameter | Result |
|---|---|
| Total Marks | 409 |
| Average Marks | 81.8 |
| Result | PASS |

## Debugging

The average calculation contains an intentional integer
division defect for the debugging demonstration.

The defect is corrected by converting the total into
a double before division.

## Stack Trace Analysis

ArrayIndexOutOfBoundsException is demonstrated by
accessing an invalid array index.

## Learning Reflection

This assignment helps develop knowledge of Maven,
dependency management, unit testing, breakpoints,
variable inspection and exception handling.

## Technologies Used

- Java 21
- Maven
- JUnit
- Visual Studio Code
- Git and GitHub
