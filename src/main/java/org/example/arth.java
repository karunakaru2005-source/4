package org.example;

public class arth {
    public static void main(String[] args) {
        // Declaring integer variables
        int a = 15;
        int b = 4;

        // 1. Addition (+)
        int sum = a + b;
        System.out.println("Addition (a + b) = " + sum); // Outputs 19

        // 2. Subtraction (-)
        int difference = a - b;
        System.out.println("Subtraction (a - b) = " + difference); // Outputs 11

        // 3. Multiplication (*)
        int product = a * b;
        System.out.println("Multiplication (a * b) = " + product); // Outputs 60

        // 4. Integer Division (/)
        // Note: Because both variables are integers, the decimal part is cut off.
        int quotient = a / b;
        System.out.println("Integer Division (a / b) = " + quotient); // Outputs 3

        // 5. Modulus (%)
        // Returns the leftover remainder from the division.
        int remainder = a % b;
        System.out.println("Modulus/Remainder (a % b) = " + remainder); // Outputs 3
    }
}

