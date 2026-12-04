
# Debugging Report

## Assignment 4 - Maven, IDE and Debugging

## 1. Objective

To identify and correct a logical defect using
breakpoints and variable inspection in VS Code.

## 2. Logical Defect

The average calculation performs integer division
instead of floating-point division.

Incorrect code:

    double average = total / marks.length;

## 3. Expected and Incorrect Results

| Parameter | Value |
|---|---|
| Total Marks | 409 |
| Number of Subjects | 5 |
| Incorrect Average | 81.0 |
| Expected Average | 81.8 |

## 4. Debugging Procedure

1. Run the application.
2. Identify the incorrect average.
3. Run Maven tests to identify the failed test.
4. Set a breakpoint at the average calculation.
5. Start the Java debugger.
6. Inspect total and marks.length.
7. Identify integer division as the root cause.
8. Correct the calculation using type casting.
9. Execute the tests again.

## 5. Corrected Code

    double average = (double) total / marks.length;

## 6. Expected Result After Correction

- Total Marks: 409
- Average Marks: 81.8
- Result: PASS
- Tests Passed: 4

## 7. Stack Trace Analysis

Exception Type:
ArrayIndexOutOfBoundsException

Source:
StackTraceDemo.java, main method.

Cause:
The program accesses index 5 in an array
containing only three elements.

Valid indices are 0, 1 and 2.

Next Debugging Step:
Set a breakpoint at the array access statement
and inspect the array length and requested index.

Suggested Correction:
Access a valid index or check the index before
accessing the array.

## 8. Learning Reflection

Breakpoints and variable inspection help identify
logical defects. Stack traces help locate runtime
exceptions. Maven simplifies compilation, testing
and packaging.
