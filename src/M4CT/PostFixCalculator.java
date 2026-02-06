package M4CT;
/**
 * CSC400 Module 4 Critical Thinking, Option #1
 * Postfix Calculator
 *
 * Evaluates arithmetic expressions written in postfix notation using a stack (Deque).
 * Supports +, -, *, /, and % operators.
 * Can optionally print a step-by-step trace of the evaluation.
 * Can also read multiple expressions from a text file (one expression per line).
 */
/*
 * M2CT BagDS - Project Task List
 *
 * -----Project Start and Logic Steps-----
 * // DONE: Build main skeleton within class
 * // DONE: Build understanding of logic (initial psudocode)
 * 			DONE-Determine what HELPER METHODS can be abstracted
 * 			DONE-Adjust psudocode
 * 
 * -----HELPER METHODS-----
 * DONE: Build Helper Methods section - clearly label
 * 		DONE-METHOD - is Int? method
 * 		DONE-METHOD - is operator? method
 * 		DONE-METHOD - apply operator method
 * 		DONE-METHOD - Clean expression - how to break it into individual items - name expElements
 * 			DONE-trim expression and store in string variable - name expression
 * 			DONE-Store individual items from expression in String - name expElements
 *  		DONE-deal with no spaces in between elements
 *  		DONE-deal with spaces in between elements - multi-spaces and tabs
 *  	DONE-METHOD - Require at least two operands
 *  	DONE-JavaDoc Helper methods
 *  	DONE-COMMIT!!
 *  
 * -----Evaluate Method-----
 * DONE: create PUBLIC evaluatePostfix method
 * 			-return 0 for now
 * DONE: determine Imports
 *			-deque option (more in line with java documentation)
 *
 * DONE: create Deque stack <Integer> - name operandStack
 * DONE: create Sting of elements by calling expElements METHOD (pass postfixExpression) - elements
 * DONE: Loop through elements using helper methods
 * DONE: Make sure no extra operands are left
 * DONE: update return
 * DONE: Create Printer HELPER METHODS
 * DONE: Update methods to include trace and print expression (I want to practice using trace and optional debugging printouts
 * DONE: Create testing HELPER METHOD
 * 
 * -----Text file reading logic------
 * DONE: add additional imports
 * DONE: Create Helper Method to read file, clean rows and data and pass to evaluation methods
 * DONE: create text file within project folder to be read
 * DONE: create conditional test and read call for text file
 * DONE: Run Test
 * DONE: Screen Shots
 * DONE: Final Commit
 * DONE: Push to GITHUB
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PostFixCalculator {
	
//----------------------------------------------------
//Helper Methods
//These methods support postfix expression evaluation
//----------------------------------------------------
	
	/**
	 * Breaks a postfix expression string into individual expression elements.
	 * <p>
	 * If the expression contains spaces, it will be split by whitespace to support
	 * multi-digit operands. If there are no spaces, the
	 * expression is split into single characters to support single-digit operands.
	 * </p>
	 *
	 * @param postfixExpression the raw postfix expression input
	 * @return a String array of expression elements in order
	 * @throws IllegalArgumentException if the expression is null, blank, or produces no elements
	 */
	private String[] expElements(String postfixExpression) {
		
		if (postfixExpression == null) {
			throw new IllegalArgumentException ("ERROR: Invalid postfix expression - Expression passed null");
		}
		
		String expression = postfixExpression.trim(); // trim leading and trailing spaces
	    if (expression.isEmpty()) {
	        throw new IllegalArgumentException("ERROR: Invalid postfix expression - Expression trim passed empty String");
	    }
	    
		String [] elements; // store each element
		
		// Break the postfix expression into individual elements
		// Supports both single-digit and multi-digit operands
		if (expression.contains(" ")) {
	        elements = expression.split("\\s+");	//deals with one space, multi-spaces, and even tabs
	    } else {
	    	elements = new String[expression.length()];
	        for (int i = 0; i < expression.length(); i++) {
	        	elements[i] = String.valueOf(expression.charAt(i));
	        }
	    }	
        if (elements.length == 0) {
        	throw new IllegalArgumentException("ERROR: Invalid postfix expression - No Elements after cleaning and spliting");
        }
		return elements;
	}
	
	/**
	 * Checks whether a given string represents a valid integer value.
	 * <p>
	 * This method safely handles nulls and extra whitespace, returning false if the
	 * value cannot be parsed as an integer.
	 * </p>
	 *
	 * @param element the string to test
	 * @return true if the string can be parsed as an integer, otherwise false
	 */
	private boolean isIntChck(String element) {
		if (element == null) {
			return false;
		}
		String cleaned = element.trim();
		if (cleaned.isEmpty()) {
			return false;
		}

		try {
			Integer.parseInt(cleaned);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}
	
	/**
	 * Checks whether a given string is one of the supported operators for this calculator.
	 * <p>
	 * Supported operators are: +, -, *, /, and %.
	 * </p>
	 *
	 * @param element the string to test
	 * @return true if the string matches a supported operator, otherwise false
	 */
	private boolean isOperator(String element) {
		if (element == null) {
			return false;
		}
		
		String opCleaned = element.trim();
		
	    return opCleaned.equals("+") ||
	    		opCleaned.equals("-") ||
	    		opCleaned.equals("*") ||
	    		opCleaned.equals("/") ||
	    		opCleaned.equals("%");
	}
	
	/**
	 * Applies the given arithmetic operator to two operands and returns the result.
	 * <p>
	 * Operand order matters for subtraction and division:
	 * (a - b) and (a / b). This method also prevents division/modulus by zero.
	 * </p>
	 *
	 * @param a the left operand
	 * @param b the right operand
	 * @param operator the operator to apply (+, -, *, /, %)
	 * @return the computed result of a (operator) b
	 * @throws IllegalArgumentException if the operator is null/unsupported or if dividing/modding by zero
	 */
	private int applyOperator(int a, int b, String operator) {
		if (operator == null) {
			throw new IllegalArgumentException("ERROR: Invalid postfix expression - Operator passed null");
		}
		
	    switch (operator.trim()) {
	        case "+":
	            return a + b;
	        case "-":
	            return a - b;
	        case "*":
	            return a * b;
	        case "/":
	            if (b == 0) {
	                throw new IllegalArgumentException("ERROR: Invalid postfix expression - Cannot divide by 0");
	            }
	            return a / b;
	        case "%":
	            if (b == 0) {
	                throw new IllegalArgumentException("ERROR: Invalid postfix expression - no % of 0");
	            }
	            return a % b;
	        default:
	            throw new IllegalArgumentException("ERROR: Invalid postfix expression - no matching operator");
	    }
	}
	
	/**
	 * Ensures that the operand stack contains at least two values before applying an operator.
	 * <p>
	 * Postfix operators require two operands. If the stack does not contain two values,
	 * the postfix expression is invalid.
	 * </p>
	 *
	 * @param operandStack the stack holding operands during evaluation
	 * @throws IllegalArgumentException if the stack is null or contains fewer than two operands
	 */
	private void requireTwoOperands(Deque<Integer> operandStack) {

	    if (operandStack == null || operandStack.size() < 2) {
	        throw new IllegalArgumentException("ERROR: Invalid postfix expression - Require at least 2 Operands");
	    }
	}
	
	/**
	 * Prints a single line of output only when trace mode is enabled.
	 *
	 * @param trace true to print debug output, false to remain silent
	 * @param message the message to print
	 */
	private void printLine(boolean trace, String message) {
	    if (trace) {
	        System.out.println(message);
	    }
	}
	
	/**
	 * Prints the current state of the operand stack only when trace mode is enabled.
	 *
	 * @param trace true to print debug output, false to remain silent
	 * @param operandStack the stack of operands being used during evaluation
	 */
	private void printStack(boolean trace, Deque<Integer> operandStack) {
	    if (trace) {
	        System.out.println("Stack: " + operandStack);
	    }
	}
	
	/**
	 * Runs a single postfix expression test and prints the result or an error message.
	 * This is used to demonstrate valid and invalid expressions without crashing the program.
	 *
	 * @param calc the calculator instance
	 * @param expression the postfix expression to evaluate
	 * @param trace true to print step-by-step evaluation output
	 */
	private static void runTest(PostFixCalculator calc, String expression, boolean trace) {
	    try {
	        int result = calc.evaluatePostfix(expression, trace);
	        if (!trace) {
	            System.out.println("Expression: " + expression);
	            System.out.println("Result: " + result);
	            System.out.println();
	        }
	    } catch (IllegalArgumentException ex) {
	        System.out.println("Postfix Expression Provided:");
	        System.out.println(expression);
	        System.out.println("ERROR: Invalid postfix expression");
	        System.out.println();
	    }
	}
	
	/**
	 * Reads postfix expressions from a text file (one expression per line),
	 * evaluates each expression, and prints either the result or an error.
	 *
	 * @param filePath the path to the text file
	 * @param trace true to print step-by-step stack tracing for each expression
	 * @throws IllegalArgumentException if the file cannot be read
	 */
	private void evaluateFromFile(String filePath, boolean trace) {
		List<String> lines;
		
		try {
			lines = Files.readAllLines(Path.of(filePath));
		} catch (IOException e) {
			throw new IllegalArgumentException("ERROR: Could not read file: " + filePath);
		}
		
		int lineNumber = 1;
		
		for (String line: lines) {
			String expression = (line == null) ? "" : line.trim();
			
			// Skip blank lines
			if (expression.isEmpty()) {
				lineNumber++;
				continue;
			}
			
	        System.out.println("========================================");
	        System.out.println("File Line " + lineNumber + ": " + expression);
	        
	        try {
	        	int result = evaluatePostfix(expression, trace);
	        	System.out.println("Result: " + result);
	        } catch (IllegalArgumentException ex) {
	        	System.out.println("ERROR: Invalid postfix expression ");
	        }
	        
	        System.out.println();
	        lineNumber++;
		}
	}
	
//----------------------------------------------------
//Evaluation Loops
//----------------------------------------------------
	/**
	 * Method Overload:
	 * Evaluates a postfix expression without printing step-by-step trace output.
	 *
	 * @param postfixExpression the postfix expression to evaluate
	 * @return the final computed result
	 */
	public int evaluatePostfix(String postfixExpression) {
		// Default behavior, no trace output
		return evaluatePostfix(postfixExpression, false);
	}
	
	/**
	 * Method Overload: Evaluates a postfix expression and optionally prints step-by-step trace output.
	 *
	 * @param postfixExpression the postfix expression to evaluate
	 * @param trace true to print the stack changes and operations, false to be silent
	 * @return the final computed result
	 * @throws IllegalArgumentException if the expression is invalid
	 */
	public int evaluatePostfix(String postfixExpression, boolean trace) {
		
		// Create stack using deque ADT
		Deque<Integer> operandStack = new ArrayDeque<>();
		String[] elements = expElements(postfixExpression);
		
		printLine(trace, "Postfix Expression Provided:");
		printLine(trace, postfixExpression);
		printLine(trace, "");
		
		int step = 1;
		
		//Expression loop
		for (String element : elements) {
			String cleaned = element == null ? "": element.trim();
			
			if (isIntChck(cleaned)) {
				int value = Integer.parseInt(cleaned);
				operandStack.push(value);
				
	            printLine(trace, "Step " + step + "  Read element: " + cleaned + "   (push)");
	            printStack(trace, operandStack);
	            printLine(trace, "");
	            step++;
	            
			} else if (isOperator(cleaned)) {
				requireTwoOperands(operandStack);
				
				int b = operandStack.pop(); 
				int a = operandStack.pop();
				
				int result = applyOperator(a, b, cleaned);
				operandStack.push(result);
			
	            printLine(trace, "Step " + step + "  Read element: " + cleaned + "   (apply)");
	            printLine(trace, "Operation: " + a + " " + cleaned + " " + b + " = " + result);
	            printStack(trace, operandStack);
	            printLine(trace, "");
	            step++;
	            
			} else {
				throw new IllegalArgumentException("ERROR: Invalid postfix expression - Invalid element found");
			}
		}
		
		if (operandStack.size() != 1) {
		    throw new IllegalArgumentException("ERROR: Invalid postfix expression - Extra operands remain");
		}
		
		int finalAnswer = operandStack.pop();
		
	    printLine(trace, "No more elements to work with");
	    printLine(trace, "Final answer = " + finalAnswer);
	    printLine(trace, "------------------------------\n");

		return finalAnswer;
	}
	
	
//----------------------------------------------------
//Main Method and Testing
//----------------------------------------------------	
	public static void main(String[] args) {

		PostFixCalculator calc = new PostFixCalculator();
		
		// If path is provided then it will read from file.
		// If not it will move to the expressions below
		if (args.length > 0) {
		    calc.evaluateFromFile(args[0], true);
		    return;
	    }

	    // Valid single-digit (no spaces)
	    runTest(calc, "42*3+", true);

	    // Valid single-digit (no spaces)
	    runTest(calc, "53+7*", true);

	    // Valid multi-digit (spaces required)
	    runTest(calc, "12 9 + 5 -", true);

	    // Invalid expression (missing operand)
	    runTest(calc, "42*+", true);
	}
}
