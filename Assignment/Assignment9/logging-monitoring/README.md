# Assignment 9 – Logging and Monitoring in Spring Boot

## 1. Project Overview

This project demonstrates logging and application monitoring in a Spring Boot application.

It implements SLF4J logging, appropriate logging levels, request ID tracking using MDC, sensitive information protection, and Spring Boot Actuator for application health and performance monitoring.

The project simulates a student registration service to demonstrate real-world logging scenarios.

## 2. Technologies Used

- Java 21
- Spring Boot 4.2.1
- Maven
- Spring Web
- Spring Boot Actuator
- SLF4J
- Logback
- Spring Boot Logging
- IntelliJ IDEA

## 3. Project Structure

```text
logging-monitoring/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/assignment/logging_monitoring/
│       │       │
│       │       ├── controller/
│       │       │   └── StudentController.java
│       │       │
│       │       ├── service/
│       │       │   └── StudentService.java
│       │       │
│       │       ├── filter/
│       │       │   └── RequestIdFilter.java
│       │       │
│       │       └── LoggingMonitoringApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 4. Features Implemented

### A. SLF4J Logging

SLF4J is used as the logging API.

Logger initialization:

```java
private static final Logger logger =
        LoggerFactory.getLogger(StudentService.class);
```

### B. Logging Levels

Different logging levels are used based on the situation.

| Level | Purpose |
|---|---|
| DEBUG | Detailed execution information |
| INFO | Successful application operations |
| WARN | Validation failures and unexpected situations |
| ERROR | Service failures and exceptions |

Examples:

- Application startup – INFO
- Starting student registration – DEBUG
- Missing student name – WARN
- Invalid student age – WARN
- Service failure – ERROR

### C. Request ID Tracking

A custom `RequestIdFilter` extends `OncePerRequestFilter`.

For every incoming HTTP request:

1. A unique UUID is generated.
2. The ID is stored in SLF4J MDC.
3. The ID is included in application logs.
4. The ID is returned through the `X-Request-ID` response header.
5. MDC is cleared after request processing.

This helps identify all log messages associated with a particular request.

### D. Sensitive Information Protection

The application avoids logging:

- Passwords
- JWT tokens
- Password reset tokens
- OTPs
- Unnecessary personal information

Exception messages are also reviewed before logging to prevent accidental exposure of sensitive information.

## 5. Logging Configuration

File: `src/main/resources/application.properties`

```properties
logging.level.root=INFO

logging.level.com.assignment.logging_monitoring.service.StudentService=DEBUG

logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%X{requestId:-NO-REQUEST}] [%thread] %logger{36} : %msg%n
```

### Explanation

- `logging.level.root=INFO` – Sets the default logging level.
- `logging.level...StudentService=DEBUG` – Enables DEBUG logs for StudentService.
- `%d` – Displays the timestamp.
- `%-5level` – Displays the logging level.
- `%X{requestId:-NO-REQUEST}` – Displays the request ID from MDC.
- `%thread` – Displays the thread name.
- `%logger{36}` – Displays the logger name.
- `%msg` – Displays the log message.

## 6. Student Registration API

Base URL:

`http://localhost:8080`

### A. Successful Student Registration

**Method:** GET

```text
http://localhost:8080/students/register?name=Arun&age=21
```

Expected response:

```text
Student registered successfully
```

Expected log level: INFO

### B. Invalid Student Age

**Method:** GET

```text
http://localhost:8080/students/register?name=Arun&age=15
```

Expected response:

```text
Student must be at least 18 years old
```

Expected log level: WARN

### C. Missing Student Name

**Method:** GET

```text
http://localhost:8080/students/register?name=&age=21
```

Expected response:

```text
Student name is required
```

Expected log level: WARN

### D. Simulated Service Failure

**Method:** GET

```text
http://localhost:8080/students/test-error
```

Expected response:

```text
Student registration could not be completed
```

Expected log level: ERROR

Note: The service failure is deliberately simulated using a RuntimeException. The exception is caught by the service, so this endpoint returns a normal response rather than an HTTP 500 error.

## 7. Request ID Verification

Every incoming request receives a unique request ID.

### Response Header

```text
X-Request-ID: <generated-uuid>
```

To verify:

1. Open Chrome Developer Tools.
2. Navigate to the Network tab.
3. Send a request to the student registration endpoint.
4. Select the request.
5. Open Headers.
6. Check Response Headers for `X-Request-ID`.

The same ID should appear in the corresponding application log entries.

## 8. Spring Boot Actuator Configuration

The following property enables the required Actuator endpoints:

```properties
management.endpoints.web.exposure.include=health,info,metrics
```

### A. Application Health

URL:

[http://localhost:8080/actuator/health](http://localhost:8080/actuator/health)

Checks whether the application is healthy.

### B. Liveness

[http://localhost:8080/actuator/health/liveness](http://localhost:8080/actuator/health/liveness)

Checks whether the application process is alive.

### C. Readiness

[http://localhost:8080/actuator/health/readiness](http://localhost:8080/actuator/health/readiness)

Checks whether the application is ready to receive traffic.

### D. Available Metrics

[http://localhost:8080/actuator/metrics](http://localhost:8080/actuator/metrics)

Displays the list of available application metrics.

## 9. JVM Monitoring

### JVM Memory Used

[http://localhost:8080/actuator/metrics/jvm.memory.used](http://localhost:8080/actuator/metrics/jvm.memory.used)

Displays the amount of memory currently used by the JVM.

Heap memory:

[http://localhost:8080/actuator/metrics/jvm.memory.used?tag=area:heap](http://localhost:8080/actuator/metrics/jvm.memory.used?tag=area:heap)

Non-heap memory:

[http://localhost:8080/actuator/metrics/jvm.memory.used?tag=area:nonheap](http://localhost:8080/actuator/metrics/jvm.memory.used?tag=area:nonheap)

Other useful metrics:

- [JVM Memory Maximum](http://localhost:8080/actuator/metrics/jvm.memory.max)
- [JVM Live Threads](http://localhost:8080/actuator/metrics/jvm.threads.live)
- [JVM Garbage Collection Pause](http://localhost:8080/actuator/metrics/jvm.gc.pause)
- [Process CPU Usage](http://localhost:8080/actuator/metrics/process.cpu.usage)
- [System CPU Usage](http://localhost:8080/actuator/metrics/system.cpu.usage)
- [Disk Free](http://localhost:8080/actuator/metrics/disk.free)

## 10. HTTP Request Monitoring

HTTP request metrics are available through:

[http://localhost:8080/actuator/metrics/http.server.requests](http://localhost:8080/actuator/metrics/http.server.requests)

This metric provides:

- COUNT – Number of recorded requests.
- TOTAL_TIME – Combined request processing time.
- MAX – Maximum recorded request duration.

### Filter Requests by HTTP Status

Successful requests:

[http://localhost:8080/actuator/metrics/http.server.requests?tag=status:200](http://localhost:8080/actuator/metrics/http.server.requests?tag=status:200)

Not Found errors:

[http://localhost:8080/actuator/metrics/http.server.requests?tag=status:404](http://localhost:8080/actuator/metrics/http.server.requests?tag=status:404)

Internal Server Errors:

[http://localhost:8080/actuator/metrics/http.server.requests?tag=status:500](http://localhost:8080/actuator/metrics/http.server.requests?tag=status:500)

Note: These metrics show only requests recorded so far. A status-specific metric may not have data until a request with that status occurs. The simulated service failure in this project is caught and does not produce an HTTP 500 response.

## 11. Sample Sanitized Log Extract

```text
2026-12-29 11:01:24.354 INFO  [REQUEST_ID_1] [http-nio-8080-exec-1] StudentService : Student registered successfully

2026-12-29 11:01:36.558 WARN  [REQUEST_ID_2] [http-nio-8080-exec-2] StudentService : Student registration failed: Invalid age

2026-12-29 11:01:42.402 WARN  [REQUEST_ID_3] [http-nio-8080-exec-3] StudentService : Student registration failed: Invalid age

2026-12-29 11:02:00.000 ERROR [REQUEST_ID_4] [http-nio-8080-exec-4] StudentService : Student registration service failed
```

The request IDs above are placeholders. Replace them with actual IDs if submitting a verbatim log extract.

## 12. Production Monitoring Checklist

| Category | What to monitor |
|---|---|
| Availability | Application health and uptime |
| Readiness | Application readiness |
| Latency | HTTP response time |
| Errors | HTTP 4xx and 5xx responses |
| JVM Memory | Heap and non-heap memory |
| CPU | Process and system CPU usage |
| Garbage Collection | GC pause duration |
| Disk | Available disk space |
| Threads | Active JVM threads |

### Example Alert Thresholds

These are illustrative thresholds that should be adjusted according to application requirements.

| Metric | Example threshold |
|---|---|
| Application Health | DOWN |
| API Response Time | Above 2 seconds |
| HTTP 5xx Error Rate | Above 5% |
| JVM Heap Usage | Above 85% continuously |
| Disk Usage | Above 90% |

### Test the application

1. Test student registration.
2. Test invalid student age.
3. Test simulated service failure.
4. Verify request IDs in response headers.
5. Check application health using Actuator.
6. Check JVM memory metrics.
7. Check HTTP request metrics.

## 13. Conclusion

This project demonstrates the importance of logging and monitoring in Spring Boot applications.

SLF4J logging helps developers understand application execution and troubleshoot failures. Request ID tracking makes it easier to trace individual requests. Sensitive information protection improves security. Spring Boot Actuator provides health information and JVM and HTTP metrics.

These practices help make applications easier to maintain, troubleshoot and monitor in production environments.
