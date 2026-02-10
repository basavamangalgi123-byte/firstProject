# firstProject

A simple command-line calculator in Java that performs basic arithmetic operations.

## Features

- Addition
- Subtraction
- Multiplication
- Division (with zero-division handling)
- Interactive menu-driven interface
- Input validation

## Prerequisites

- Java Development Kit (JDK) 8 or higher

## Compilation

To compile the calculator, run:

```bash
javac Main.java Calculator.java
```

## Usage

To run the calculator:

```bash
java Main
```

Follow the on-screen prompts to:
1. Select an operation (1-5)
2. Enter the first number
3. Enter the second number
4. View the result

Select option 5 to exit the calculator.

## Example

```
=================================
   Command-Line Calculator
=================================

Select an operation:
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Exit

Enter your choice (1-5): 1
Enter first number: 10
Enter second number: 5

Result: 10.0 + 5.0 = 15.0
```

## Error Handling

- Division by zero is prevented with an appropriate error message
- Invalid input (non-numeric values) is handled gracefully
- Invalid menu choices are rejected with feedback
