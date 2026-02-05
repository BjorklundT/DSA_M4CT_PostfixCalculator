package M4CT;

/*
 * M2CT BagDS - Project Task List
 *
 * Project Start and Logic Steps
 * // DONE: Build main skeleton within class
 * // DONE: Build understanding of logic (initial psudocode)
 * 			DONE-Determine what HELPER METHODS can be abstracted
 * 			DONE-Adjust psudocode
 * 
 * HELPER METHODS
 * // DONE: Build Helper Methods section - clearly label
 * 			DONE-METHOD - is Int? method
 * 			DONE-METHOD - is operator? method
 * 			DONE-METHOD - apply operator method
 * 			DONE-METHOD - Clean expression - how to break it into individual items - name expElements
 * 				DONE-trim expression and store in string variable - name expression
 * 				DONE-Store individual items from expression in String - name expElements
 *  			DONE-deal with no spaces in between elements
 *  			DONE-deal with spaces in between elements - multi-spaces and tabs
 *  		DONE-METHOD - Require at least two operands
 *  		DONE-JavaDoc Helper methods
 *  		DONE-COMMIT!!
 *  
 * // DONE: create PUBLIC evaluatePostfix method
 * 			-deal with null and empty values with Illegal Argument Exception
 * 			-return 0 for now
 * // DONE: determine Imports
 *			-deque option (more in line with java documentation)
 *
 * // DONE: create Deque stack <Integer> - name operandStack
 * // TODO: Loop through expressing elements
 * 
 * 
 * 
 * 
 * // TODO: Go back add exception handling 
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class PostFixCalculator {
	
	//----------------------------------------------------
	//Helper Methods
	//These methods support postfix expression evaluation
	//----------------------------------------------------
	
	/**
	 * Breaks a postfix expression string into individual expression elements.
	 * <p>
	 * If the expression contains spaces, it will be split by whitespace to support
	 * multi-digit operands (example: "12 3 + 4 *"). If there are no spaces, the
	 * expression is split into single characters to support single-digit operands
	 * (example: "42*3+").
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
	    
		String [] expElements; // store each element
		
		// Break the postfix expression into individual elements
		// Supports both single-digit and multi-digit operands
		if (expression.contains(" ")) {
	        expElements = expression.split("\\s+");	//deals with one space, multi-spaces, and even tabs
	    } else {
	        expElements = new String[expression.length()];
	        for (int i = 0; i < expression.length(); i++) {
	            expElements[i] = String.valueOf(expression.charAt(i));
	        }
	    }	
        if (expElements.length == 0) {
        	throw new IllegalArgumentException("ERROR: Invalid postfix expression - No Elements after cleaning and spliting");
        }
		return expElements;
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
	                throw new IllegalArgumentException("Error: Invalid postfix expression - Cannot divide by 0");
	            }
	            return a / b;
	        case "%":
	            if (b == 0) {
	                throw new IllegalArgumentException("Error: Invalid postfix expression - no % of 0");
	            }
	            return a % b;
	        default:
	            throw new IllegalArgumentException("Error: Invalid postfix expression - no matching operator");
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
	        throw new IllegalArgumentException("Error: Invalid postfix expression - Require at least 2 Operands");
	    }
	}
	
	public int evaluatePostfix(String postfixExpression) {
		
		if (postfixExpression == null || postfixExpression.trim().isEmpty()) {
			throw new IllegalArgumentException("Error: Invalid postfix expression"); 		// ************ Can we abstract
		}
		
		// Create stack using deque ADT
		Deque<Integer> operandStack = new ArrayDeque<>();
		
		//Expression loop

		
		return 0;
	}
	
	
    public static void main(String[] args) {

    }
}
