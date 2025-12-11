package com.project1;

import java.util.Scanner;

public class Calculator {

	double a, b;
    String operation;

    Calculator(double a, double b, String operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }

    double calculate() {
        switch (operation.toLowerCase()) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Division by zero not allowed");
                }
                return a / b;
            default:
                System.out.println("Invalid operation");
                return 0;
        }
    }
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (+,-,*,/): ");
        String operation = sc.next();

        Calculator calculator = new Calculator(a, b, operation);

        System.out.println("Result = " + calculator.calculate());
    }
    


}
