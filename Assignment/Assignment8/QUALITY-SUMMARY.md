# Assignment 8 – Code Quality Summary

## 1. Tools Used
- JUnit 5 – Unit testing
- Mockito – Mocking dependencies
- MockMvc – REST API integration testing
- JaCoCo 0.8.14 – Code coverage analysis
- Checkstyle – Code quality analysis

## 2. Testing Results
- Maven test execution: BUILD SUCCESS
- Maven verification: BUILD SUCCESS
- Instruction coverage: 82%
- Branch coverage: 90%
- Classes covered: 6 out of 6

## 3. Code Quality Findings

Checkstyle identified the following issues:

| Finding | Severity |
|---|---|
| Missing Javadoc comments | Low |
| Wildcard imports | Low |
| Missing package documentation | Low |
| Magic numbers | Medium |
| Hidden fields | Medium |
| Parameters not declared final | Low |
| Design-for-extension warnings | Low |
| Tab characters | Low |

## 4. Recommendations
1. Add Javadoc comments to classes and methods.
2. Replace wildcard imports with specific imports.
3. Replace magic numbers with named constants.
4. Improve constructor and setter parameter naming.
5. Use consistent indentation.
6. Add package documentation where appropriate.

## 5. Coverage Explanation
JaCoCo reports 82% instruction coverage and 90% branch coverage.

Code coverage measures how much code is executed during tests. It does not guarantee that the application is free from defects.

## 6. Conclusion
The Grade Calculator application successfully passed Maven testing and verification. JUnit, Mockito and MockMvc tests were executed, JaCoCo generated the coverage report, and Checkstyle identified areas for code-quality improvement.
