# Day 16 - Concurrency Essentials

## Objective

To understand Java concurrency concepts and execute multiple independent tasks simultaneously using threads, ExecutorService, Callable, Future and CompletableFuture.

## Project Name

Price Aggregator and Library Availability Checker

## Technologies Used

- Java
- ExecutorService
- Callable
- Future
- CompletableFuture
- Thread API

## Description

This assignment demonstrates Java concurrency using two examples.

### 1. Price Aggregator

The Price Aggregator fetches product prices from three simulated suppliers.

It demonstrates sequential execution, concurrent execution using ExecutorService and Callable, and asynchronous execution using CompletableFuture.

It also compares execution times and handles supplier failures.

### 2. Library Availability Checker

The Library Availability Checker demonstrates concurrency in a Library Management System.

It checks the availability of three books simultaneously using CompletableFuture.

If one availability check fails, exceptionally() handles the failure without stopping the other checks.

## Concepts Covered

### Threads and Executors

Threads allow multiple tasks to execute concurrently. ExecutorService manages a group of threads and executes submitted tasks.

### Callable and Runnable

Runnable executes a task without returning a result.

Callable executes a task and returns a result. It can also throw exceptions.

### Future

Future represents the result of an asynchronous task. The get() method waits until the result becomes available.

### CompletableFuture

CompletableFuture supports asynchronous programming and allows multiple tasks to be executed and combined.

Methods demonstrated:

- supplyAsync()
- thenApply()
- thenCombine()
- allOf()
- exceptionally()

## Features

- Fetch prices from three simulated suppliers.
- Compare sequential and concurrent execution times.
- Execute tasks using ExecutorService and Callable.
- Retrieve asynchronous results using Future.
- Fetch prices using CompletableFuture.
- Transform and combine asynchronous results.
- Handle supplier failures without crashing.
- Check multiple library books concurrently.
- Handle library availability check failures.

## Expected Result

Sequential execution takes longer because tasks execute one after another.

ExecutorService and CompletableFuture reduce waiting time by running independent tasks concurrently.

The Library Availability Checker checks multiple books at the same time and handles a failed availability request.

## Conclusion

This assignment demonstrates how Java concurrency improves performance when multiple independent tasks need to be executed.

These concepts are useful in real-world applications such as library availability checks, database operations, API requests and bulk notifications.