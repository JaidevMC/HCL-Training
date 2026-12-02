# Day 15 Optional and Date Time API

## Objective

To understand Java Optional patterns and the Java Date and Time API.

## Project Name

Subscription Calculator

## Technologies Used

Java 21

Optional API

Java Date and Time API

Collections Framework

## Project Description

This project demonstrates the use of Java Optional and Date and Time API through a Subscription Calculator application.

The application manages subscription details, calculates expiry dates, finds remaining days, handles grace periods, and converts time between IST and UTC.

## Concepts Implemented

### Optional API

Optional of

Optional ofNullable

Optional empty

Map

FlatMap

OrElse

OrElseGet

OrElseThrow

### Date and Time API

LocalDate

LocalDateTime

ZonedDateTime

Duration

Period

DateTimeFormatter

Time Zones

## Features

1. Creates and stores subscription details.
2. Finds subscriptions using Optional.
3. Handles missing subscriptions using a custom exception.
4. Calculates subscription expiry dates.
5. Calculates the number of remaining days.
6. Calculates a seven day grace period.
7. Displays subscription status.
8. Calculates subscription duration using Period.
9. Formats dates and times using DateTimeFormatter.
10. Calculates time differences using Duration.
11. Converts Indian Standard Time to Coordinated Universal Time.

## Important Concepts

### Optional

Optional helps avoid null related errors and provides a safe way to handle values that may be unavailable.

### Date and Time API

The Java Date and Time API provides classes for handling dates, times, durations, periods, and time zones.

### Custom Exception

A custom exception is used when a requested subscription cannot be found.

### Time Zone Conversion

ZonedDateTime is used to convert date and time values between IST and UTC.

## Important Rules

No method returns null.

No java.util.Date is used.

Find by ID methods return Optional.

Optional is used for return values instead of fields and method parameters.

All date and time operations use the Java Date and Time API.

## Conclusion

This project demonstrates how Optional helps avoid null related errors and how the Java Date and Time API simplifies subscription expiry calculations, grace periods, date formatting, duration calculations, and time zone conversions.

# Output

SUBSCRIPTION CALCULATOR
Optional of: Arun
Optional empty: true
Customer name using map: ARUN
Expiry using flatMap: 2027-01-01
orElse: Guest
orElseGet: Default Customer
SUBSCRIPTION DETAILS
ID: 101
Customer: Arun
Start Date: 2026-12-01
Expiry Date: 2027-01-01
Today's Date: 2026-12-02
Days Remaining: 30
Grace Period End Date: 2027-01-08
Status: Active
Subscription Period: 1 months and 0 days
Appointment: 15-12-2026 10:30
Duration: 2 hours and 30 minutes
IST: 2026-12-02T10:00+05:30[Asia/Kolkata]
UTC: 2026-12-02T04:30Z[UTC]
Custom Exception: Subscription not found for ID: 999
PROGRAM COMPLETED