package com.nogueira;

import java.math.BigDecimal;
import java.util.Scanner;

public class BankSystem {
    private static final BigDecimal OPENING_BALANCE = new BigDecimal("1000");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        BigDecimal balance = OPENING_BALANCE;

        do {
            System.out.print("===== BANK SYSTEM =====\n" +
                    "\n" +
                    "1 - Check balance\n" +
                    "2 - Deposit\n" +
                    "3 - Withdraw\n" +
                    "0 - Exit\n" +
                    "\n" +
                    "Choose an option: ");
            int menuOption = sc.nextInt();

            switch (menuOption) {
                case 1 -> System.out.printf("Account balance: $%.2f%n", balance);
                case 2 -> {
                    System.out.print("Please enter the deposit amount: ");
                    BigDecimal depositAmount = sc.nextBigDecimal();

                    if (depositAmount.compareTo(BigDecimal.ZERO) > 0) {
                        balance = balance.add(depositAmount);
                        System.out.printf("Total deposit amount: $%.2f%n", depositAmount);
                    } else {
                        System.out.println("Amount must be greater than zero");
                    }
                }
                case 3 -> {
                    System.out.print("Please enter the withdrawal amount: ");
                    BigDecimal withdrawAmount = sc.nextBigDecimal();

                    if (withdrawAmount.compareTo(balance) > 0) {
                        System.out.println("Insufficient funds.");
                    } else if (withdrawAmount.compareTo(BigDecimal.ZERO) <= 0) {
                        System.out.println("Amount must be greater than zero");
                    } else {
                        balance = balance.subtract(withdrawAmount);
                        System.out.printf("Total withdrawal amount: $%.2f%n", withdrawAmount);
                    }
                }
                case 0 -> {
                    System.out.println("Thank you for banking with us.");
                    running = false;
                }
                default -> System.out.println("Invalid option");
            }

        } while (running);
        sc.close();
    }
}
