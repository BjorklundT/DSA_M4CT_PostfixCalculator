# PostFixCalculator

## CSC400 – Data Structures and Algorithms  
**Module 4 Critical Thinking Assignment (Option #1)**  
Postfix Calculator using Stack (Deque)

---

## Overview

This project implements a postfix (Reverse Polish Notation) calculator in Java using a stack-based approach. The calculator evaluates arithmetic expressions written in postfix notation and supports both single-digit and multi-digit operands.

The program demonstrates the use of the Stack Abstract Data Type (implemented using Java’s `Deque`) and applies it to a real-world problem commonly used to illustrate stack behavior.

---

## Features

- Evaluates postfix expressions using a stack
- Supports arithmetic operators:
  - Addition (`+`)
  - Subtraction (`-`)
  - Multiplication (`*`)
  - Division (`/`)
  - Modulus (`%`)
- Handles:
  - Single-digit expressions (no spaces)
  - Multi-digit expressions (space-separated)
- Detects and reports invalid postfix expressions
- Optional step-by-step trace mode for debugging and learning
- Reads and evaluates multiple expressions from a text file

---

## How It Works

1. The postfix expression is cleaned and split into individual elements.
2. Operands are pushed onto a stack.
3. When an operator is encountered:
   - Two operands are popped from the stack
   - The operation is applied
   - The result is pushed back onto the stack
4. After processing all elements:
   - A valid expression leaves exactly one value on the stack
   - That value is returned as the final result
5. Invalid expressions throw an error and are handled gracefully.

---

## Trace Mode

The calculator includes an optional **trace mode** that prints:
- Each element as it is read
- Stack contents after each operation
- The arithmetic operation being applied
- The final result

This mode is useful for learning, debugging, and creating screenshots for demonstration purposes.

---

## File Input Support

The program can read postfix expressions from a text file:
- One expression per line
- Blank lines are ignored
- Each expression is evaluated independently
- Errors do not stop processing of subsequent lines

Example file (`expressions.txt`):

423+
53+7
12 9 + 5 -
42*+


---

## Example Expressions

| Expression       | Result |
|------------------|--------|
| `42*3+`          | 11     |
| `53+7*`          | 56     |
| `12 9 + 5 -`     | 16     |
| `42*+`           | Error  |

---

## Running the Program

### Option 1: Run Built-In Tests
Simply run the program normally. Several valid and invalid expressions will be evaluated automatically.

### Option 2: Run with File Input
Provide a file path as a program argument:

java PostFixCalculator expressions.txt


The program will read and evaluate each expression in the file.

---

## Technologies Used

- Java
- `Deque` / `ArrayDeque`
- Exception handling
- File I/O (`java.nio.file`)

---

## Key Concepts Practiced

- Stack (ADT) usage
- Postfix expression evaluation
- Method decomposition and helper methods
- Error handling and validation
- Optional debugging output
- File input processing

---

## Author

Timothy Bjorklund  
CSC400 – Data Structures and Algorithms  
Colorado State University Global

---
