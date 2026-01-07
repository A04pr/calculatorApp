package calculatorApp;

import java.util.ArrayList;
import java.util.List;

/**
 * This is a basic calculator that allows the user to perform
 * a single operation on any amount of numbers with the exclusion of
 * exponential and rational operations, which may only be performed on
 * a single number.
 * 
 * @author Aidan Reed
 * @version December 19, 2025
 */
public class Calculator {
	
	private List<Double> operands;	// List of numbers to perform operation on
	private String operator;		// Operation to perform
	
	public Calculator() {
		this.operands = new ArrayList<>();
		this.operator = "";
	}
	
	/**
	 * Performs addition on a list of operands
	 * 
	 * @param list - Operands to perform addition on
	 * @return The sum of the list
	 */
	public double addition(List<Double> list) {
		double sum = 0;
		
		for(double operand : operands)
			sum += operand;
		
		return sum;
	}
	
	/**
	 * Performs subtraction on a list of operands. Subtracts all
	 * operands from the first operand in order
	 * 
	 * @param list - Operands to perform subtraction on
	 * @return The difference of the list
	 */
	public double subtraction(List<Double> list) {
		double difference = list.removeFirst();
		
		for(double operand : operands)
			difference -= operand;
		
		return difference;
	}
	
	/**
	 * Performs multiplication on a list of operands
	 * 
	 * @param list - Operands to perform multiplication on
	 * @return The product of the list
	 */
	public double multiplication(List<Double> list) {
		double product = list.removeFirst();
		
		for(double operand : operands)
			product *= operand;
		
		return product;
	}
	
	/**
	 * Performs division on a list of operands. Divides the 
	 * first operand by all following operands in order
	 * 
	 * @param list - Operands to perform subtraction on
	 * @return The difference of the list
	 */
	public double division(List<Double> list) {
		double quotient = list.removeFirst();
		
		for(double operand : operands)
			quotient /= operand;
		
		return quotient;
	}
	
	/**
	 * Performs a power operation in the format a^b.
	 * NOTE: This method currently only works for integer
	 * values, double values entered will be truncated.
	 * 
	 * @param a - Base operand
	 * @param b - Exponential operand
	 * 
	 * @return The result of a^b
	 */
	public double power(double a, double b) {
		return 0;
	}
	
	/**
	 * Performs a rational operation in the format
	 * bth root of a.
	 * NOTE: This method currently only works for integer
	 * values, double values entered will be truncated.
	 * 
	 * @param a
	 * @return
	 */
	public double rational(double a, double b) {
		return 0;
	}
	
	/**
	 * Sets the operands list to a new list of operands
	 * 
	 * @param list - A list of operands to perform an action on
	 */
	public void setOperands(List<Double> list) {
		this.operands = list;
	}

	/**
	 * Sets the operator to a new operator
	 * 
	 * @param newOperator - Operator to perform on list of operands
	 */
	public void setOperator(String newOperator) {
		this.operator = newOperator;
	}
	
}