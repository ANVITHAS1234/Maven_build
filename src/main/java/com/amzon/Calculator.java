package com.amzon;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Basic Java Calculator ===");
        
        // Input the first number
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        
        // Input the mathematical operator
        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        
        // Input the second number
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        double result;
        
        // Perform calculation based on the operator
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                break;
                
            case '-':
                result = num1 - num2;
                System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                break;
                
            case '*':
                result = num1 * num2;
                System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                break;
                
            case '/':
                // Handle edge case for division by zero
                if (num2 == 0) {
                    System.out.println("Error! Division by zero is not allowed.");
                } else {
                    result = num1 / num2;
                    System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                }
                break;
                
            default:
                System.out.println("Error! Invalid operator entered.");
                break;
        }
        
        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}