package com.nogueira;

import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantity;
        int maximum = 0, minimum = 0, evenCount = 0, oddCount = 0;
        long total = 0;

        do {
            System.out.println("===== NUMBER ANALYZER =====");
            System.out.print("How many numbers? ");
            quantity = sc.nextInt();
        } while (quantity <= 0);

        for (int i = 0; i < quantity; i++) {
            System.out.printf("Number %d: ", i + 1);
            int number = sc.nextInt();

            //ACUMULADOR
            total += number;

            //PRIMEIRO NUMERO
            if (i == 0) {
                maximum = number;
                minimum = number;
            }
            //ANALISE DE MAIOR E MENOR
            if (number > maximum) {
                maximum = number;
            }
            if (number < minimum) {
                minimum = number;
            }

            //ANALISE DE PAR OU IMPAR
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        double average = (double) total / quantity;

        System.out.printf("===== ANALYSIS =====%n" +
                        "Maximum: %d%n" +
                        "Minimum: %d%n" +
                        "Average: %.2f%n" +
                        "Even numbers: %d%n" +
                        "Odd numbers: %d%n",
                maximum, minimum, average, evenCount, oddCount);
        sc.close();
    }
}
