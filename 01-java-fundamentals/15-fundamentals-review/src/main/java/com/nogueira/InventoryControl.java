package com.nogueira;

import java.math.BigDecimal;
import java.util.Scanner;

public class InventoryControl {
    private static final String PRODUCT_NAME = "Keyboard";
    private static final BigDecimal UNIT_PRICE = new BigDecimal("150");
    private static final int OPENING_STOCK = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        int quantityInStock = OPENING_STOCK;

        do {
            System.out.print("===== INVENTORY SYSTEM =====\n" +
                    "\n" +
                    "1 - View product\n" +
                    "2 - Add stock\n" +
                    "3 - Remove stock\n" +
                    "4 - Calculate inventory value\n" +
                    "0 - Exit\n" +
                    "\n" +
                    "Choose an option: ");
            int menuOption = sc.nextInt();

            switch (menuOption) {
                case 1 -> {
                    System.out.printf("===== PRODUCT DETAILS =====%n" +
                            "Product name: %s%n" +
                            "Unit price: R$ %.2f%n" +
                            "Quantity in stock: %d%n", PRODUCT_NAME, UNIT_PRICE, quantityInStock);
                }
                case 2 -> {
                    System.out.print("Enter quantity to add: ");
                    int quantityToAdd = sc.nextInt();
                    if (quantityToAdd <= 0) {
                        System.out.print("Quantity must be greater than zero.\n");
                    } else {
                        quantityInStock += quantityToAdd;
                        System.out.printf("Stock added successfully.%n" +
                                "Quantity in stock: %d%n", quantityInStock);
                    }
                }
                case 3 -> {
                    System.out.print("Enter quantity to remove: ");
                    int quantityToRemove = sc.nextInt();
                    if (quantityToRemove <= 0) {
                        System.out.print("Quantity must be greater than zero.\n");
                    } else if (quantityToRemove > quantityInStock) {
                        System.out.printf("Insufficient stock.%n" +
                                "Available quantity: %d%n", quantityInStock);
                    } else {
                        quantityInStock -=quantityToRemove;
                        System.out.printf("Stock removed successfully.%n" +
                                "Quantity in stock: %d%n", quantityInStock);
                    }
                }
                case 4 -> {
                    BigDecimal totalInventoryValue = UNIT_PRICE.multiply(BigDecimal.valueOf(quantityInStock));
                    System.out.printf("===== INVENTORY VALUE =====%n" +
                            "Product name: %s%n" +
                            "Unit price: R$ %.2f%n" +
                            "Quantity in stock: %d%n" +
                            "Total inventory value: R$ %.2f%n ", PRODUCT_NAME, UNIT_PRICE, quantityInStock, totalInventoryValue);
                }
                case 0 -> {
                    System.out.print("Inventory system closed successfully.\n");
                    running = false;
                }
                default -> System.out.print("Invalid option. Please try again.\n");
            }


        } while (running);


        sc.close();
    }

}
