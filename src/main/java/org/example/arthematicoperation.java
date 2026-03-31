package org.example;
import java.util.Scanner;

public class arthematicoperation {



        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input two numbers
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            // Arithmetic operations
            double sum = num1 + num2;
            double difference = num1 - num2;
            double product = num1 * num2;

            // Handle division safely
            double quotient;
            if (num2 != 0) {
                quotient = num1 / num2;
            } else {
                System.out.println("Division by zero is not allowed.");
                quotient = 0;
            }

            // Output results
            System.out.println("\nResults:");
            System.out.println("Addition: " + sum);
            System.out.println("Subtraction: " + difference);
            System.out.println("Multiplication: " + product);
            System.out.println("Division: " + quotient);

            sc.close();
        }
    }

