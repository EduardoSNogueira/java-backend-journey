package com.nogueira;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigDecimal result = BigDecimal.ZERO;
        boolean validOption;
        char operation;

        System.out.print("First Number: ");
        BigDecimal firstNumber = sc.nextBigDecimal();
        System.out.print("Second Number: ");
        BigDecimal secondNumber = sc.nextBigDecimal();

        do {
            validOption = true;
            System.out.print("Operation (+, -, *, /): ");
            operation = sc.next().charAt(0);

            switch (operation) {
                case '+' -> {
                    result = firstNumber.add(secondNumber);
                }
                case '-' -> {
                    result = firstNumber.subtract(secondNumber);
                }
                case '*' -> {
                    result = firstNumber.multiply(secondNumber);
                }
                case '/' -> {
                    if (secondNumber.compareTo(BigDecimal.ZERO) != 0) {
                        result = firstNumber.divide(secondNumber, 2, RoundingMode.HALF_UP);
                    } else {
                        System.out.println("Impossible division! It is not possible to divide by zero.");
                        validOption = false;
                    }
                }
                default -> {
                    System.out.print("Invalid option! Try again.\n");
                    validOption = false;
                }
            }
        } while (!validOption);

        System.out.printf("Result: %.2f%n", result);

        sc.close();

    }
}