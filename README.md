JUnit 5 Testing Practice

A hands-on Java project demonstrating unit testing using JUnit 5 and Maven.

Topics Covered

- Basic Assertions: assertEquals(), assertTrue(), assertFalse()
- Exception Testing using assertThrows()
- Positive, Negative and Edge Test Cases
- JUnit Lifecycle Annotations: @BeforeEach
- Temporary File Testing using @TempDir
- Null Validation using assertThrows()

Test Programs

| # | Practical | Production Class | Test Class | Test Cases |
|---|---|---|---|---|
| 1 | Calculator Testing | Calculator.java | CalculatorTest.java | 5 |
| 2 | String Utility Testing | StringUtility.java | StringUtilityTest.java | 5 |
| 3 | Array Utility Testing | ArrayUtility.java | ArrayUtilityTest.java | 4 |
| 4 | Bank Account Testing | BankAccount.java | BankAccountTest.java | 3 |
| 5 | File Handling Testing | Java NIO Files API | FileUtilityTest.java | 1 |

Total Test Cases: 18

Technologies Used

- Java – Core Java
- Maven – Build Automation
- JUnit 5 – Jupiter (5.11.4)

Project Structure

    .github/demo/
    ├── pom.xml
    └── src/
        ├── main/java/com/example/
        │   ├── Calculator.java
        │   ├── StringUtility.java
        │   ├── ArrayUtility.java
        │   └── BankAccount.java
        └── test/java/com/example/
            ├── CalculatorTest.java
            ├── StringUtilityTest.java
            ├── ArrayUtilityTest.java
            ├── BankAccountTest.java
            └── FileUtilityTest.java

All classes are under the package com.example.

How to Run

Navigate to the Maven project directory:

    cd .github/demo
    mvn test

Or run from the parent repository directory:

    mvn -f ".github/demo/pom.xml" test

Expected Output

    Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Detailed Coverage

1. Calculator Testing

Methods: add, subtract, multiply, divide

Test Cases:
- Addition
- Subtraction
- Multiplication
- Division
- Division by zero

Concepts: @Test, assertEquals(), assertThrows()

2. String Utility Testing

Methods: reverse, isPalindrome, isEmpty

Test Cases:
- String reversal
- Palindrome
- Non-palindrome
- Empty string
- Null input

Concepts: assertEquals(), assertTrue(), assertFalse(), assertThrows()

3. Array Utility Testing

Methods: findMax, sum

Test Cases:
- Finding maximum value
- Calculating sum
- Single-element array
- Empty array

Concepts: Normal Cases, Edge Cases and Exception Testing

4. Bank Account Testing

Methods: deposit, withdraw, getBalance

Test Cases:
- Successful deposit
- Successful withdrawal
- Invalid withdrawal

Concepts: @BeforeEach, assertEquals(), assertThrows()

5. File Handling Testing

Test: Writing and reading a temporary file using Java NIO.

Test Cases:
- Write content
- Verify file existence
- Read the content

Concepts: @TempDir, Files.writeString(), Files.readString(), Files.exists()

Author

Prepared for Microsoft SDE-1 Interview Practice.

Beginner-friendly, interview-ready Core Java unit testing with JUnit 5.

License

This project is licensed under the MIT License.
