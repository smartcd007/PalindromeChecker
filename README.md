# Palindrome Checker

A simple Java program that checks if a number is a palindrome using interactive user input.

## Features
- Interactive user input validation
- Handles negative numbers correctly
- Graceful error handling for invalid input
- Two implementation approaches:
  - Numeric method (mathematical reversal)
  - String method (StringBuilder reverse)

## How to Use

### Compile
```bash
javac PalindromeChecker.java
```

### Run
```bash
java PalindromeChecker
```

### Example
```
Palindrome Number Checker
========================

Enter a number to check (or 'exit' to quit): 121
121 is a palindrome

Enter a number to check (or 'exit' to quit): 123
123 is not a palindrome

Enter a number to check (or 'exit' to quit): exit

Thank you for using Palindrome Number Checker!
```

## How It Works
- A palindrome number reads the same forwards and backwards
- Negative numbers are not considered palindromes
- The program loops until the user types 'exit'

## Example Palindromes
- 121, 1331, 12321, 9, 0, 1001
