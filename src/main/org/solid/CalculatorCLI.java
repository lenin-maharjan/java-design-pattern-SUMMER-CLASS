package org.solid;

import java.util.Scanner;

public class CalculatorCLI {

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Declare variables
        double firstNumber;
        double secondNumber;

        // Ask user for first number
        System.out.print("Enter first number: ");
        firstNumber = sc.nextDouble();

        // Ask user for second number
        System.out.print("Enter second number: ");
        secondNumber = sc.nextDouble();

        // Perform calculations
        double sum = firstNumber + secondNumber;
        double difference = firstNumber - secondNumber;
        double product = firstNumber * secondNumber;

        // Display results
        System.out.println("\n--- Results ---");

        System.out.println("Sum = " + sum);

        System.out.println("Difference = " + difference);

        System.out.println("Product = " + product);

        // Check division by zero
        if (secondNumber != 0) {
            double division = firstNumber / secondNumber;
            System.out.println("Division = " + division);
        } else {
            System.out.println("Cannot divide by zero");
        }

        // Close scanner
        sc.close();
    }
}