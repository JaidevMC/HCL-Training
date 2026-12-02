# Day 14 – Java Streams API

## Objective

To understand and implement the Java Streams API and Collectors API for processing and analyzing sales data.

## Project Name

Sales Analytics

## Technologies Used

- Java 21
- Java Streams API
- Collectors API
- Collections Framework
- VS Code / IntelliJ IDEA

## Project Description

This project demonstrates Java Stream operations by analyzing a list of 1,000 sample sales orders.

The program uses Stream operations and Collectors to calculate revenue, identify top customers, partition orders, calculate average order value, and generate product reports.

## Concepts Implemented

### 1. Stream Creation

- stream()
- parallelStream()

### 2. Intermediate Operations

- filter()
- map()
- flatMap()
- sorted()
- distinct()
- limit()

### 3. Terminal Operations

- reduce()
- collect()
- count()
- anyMatch()
- forEach()

### 4. Collectors API

- groupingBy()
- partitioningBy()
- toMap()
- joining()
- summingDouble()
- averagingDouble()
- summarizingDouble()

## Features

1. Generates 1,000 sample sales orders.
2. Calculates revenue by category using groupingBy() and summingDouble().
3. Identifies the top three customers based on total purchase amount.
4. Partitions orders into completed and other orders using partitioningBy().
5. Calculates average basket size using averagingDouble().
6. Generates a comma-separated product list using flatMap() and joining().
7. Filters completed orders.
8. Sorts orders by amount.
9. Calculates total revenue using reduce().
10. Checks for cancelled orders using anyMatch().
11. Converts order information into a Map using toMap().
12. Generates sales statistics using summarizingDouble().
13. Compares sequential and parallel stream execution times.

## How to Run

Step 1: Open the Day-14 folder containing SalesAnalytics.java.

Step 2: Compile the program.

    javac SalesAnalytics.java

Step 3: Run the program.

    java SalesAnalytics

## Sequential vs Parallel Streams

Sequential streams process elements one after another.

Parallel streams divide processing across multiple threads.

Parallel streams may improve performance for suitable CPU-intensive tasks.

Parallel streams may be slower for small workloads due to thread-management overhead.

The execution time can vary depending on the computer and system load.

## Important Concepts

### Stream Laziness

Intermediate operations are lazy. They execute only when a terminal operation is invoked.

### No External Mutation

The program uses Stream operations and Collectors instead of modifying shared external variables inside stream processing.

### Collectors

Collectors help group, partition, summarize, and collect stream data into useful result structures.

## Expected Deliverables

- SalesAnalytics.java
- Refactored project reports using Streams and Collectors

## Conclusion

This project demonstrates how the Java Streams API simplifies collection processing and makes data analysis easier using functional-style programming.

# Output
========== SALES ANALYTICS ==========
Total Orders: 1000

1. REVENUE BY CATEGORY
Clothing: Rs. 1273342.00
Electronics: Rs. 1326883.00
Furniture: Rs. 1286321.00
Books: Rs. 1286597.00

2. TOP 3 CUSTOMERS
Vijay: Rs. 592080.00
Anitha: Rs. 590466.00
Suresh: Rs. 580111.00

3. ORDERS PARTITIONED BY STATUS
Completed Orders: 324
Other Orders: 676

4. AVERAGE BASKET SIZE
Average Order Amount: Rs. 5173.14

5. PRODUCT LIST
Jeans, Mouse, Java Book, Table, Laptop, Keyboard, Shirt, Notebook, Chair, Mobile

6. COMPLETED ORDER COUNT
Completed Orders: 324

7. FIRST 5 ORDER AMOUNTS
Rs. 7384.00
Rs. 593.00
Rs. 2170.00
Rs. 9743.00
Rs. 3730.00

8. TOP 5 ORDERS BY AMOUNT
Order 26 - Rs. 9996.00
Order 845 - Rs. 9994.00
Order 238 - Rs. 9976.00
Order 106 - Rs. 9974.00
Order 654 - Rs. 9948.00

9. TOTAL REVENUE
Total Revenue: Rs. 5173143.00

10. CHECK CANCELLED ORDERS
Has Cancelled Orders: true

11. ORDER ID AND AMOUNT MAP
Order ID: 1, Amount: Rs. 7384.0
Order ID: 2, Amount: Rs. 593.0
Order ID: 3, Amount: Rs. 2170.0
Order ID: 4, Amount: Rs. 9743.0
Order ID: 5, Amount: Rs. 3730.0

12. SALES SUMMARY
Count: 1000
Total: Rs. 5173143.00
Average: Rs. 5173.14
Minimum: Rs. 501.00
Maximum: Rs. 9996.00

13. SEQUENTIAL VS PARALLEL STREAM
Sequential Time: 10.48 ms
Parallel Time: 4.14 ms
Sequential Result: 6257501250000
Parallel Result: 6257501250000

========== ANALYTICS COMPLETED ==========