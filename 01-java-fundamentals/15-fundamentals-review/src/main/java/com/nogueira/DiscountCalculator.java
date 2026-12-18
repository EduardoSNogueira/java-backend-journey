package com.nogueira;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class DiscountCalculator {

    private static final BigDecimal DISCOUNT_LEVEL1 = new BigDecimal("100");
    private static final BigDecimal DISCOUNT_LEVEL2 = new BigDecimal("300");
    private static final BigDecimal DISCOUNT_LEVEL3 = new BigDecimal("500");

    private static final BigDecimal DISCOUNT_RATE_LEVEL1 = new BigDecimal("0.05");
    private static final BigDecimal DISCOUNT_RATE_LEVEL2 = new BigDecimal("0.10");
    private static final BigDecimal DISCOUNT_RATE_LEVEL3 = new BigDecimal("0.15");


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Purchase amount: ");
        BigDecimal originalAmount = sc.nextBigDecimal();
        BigDecimal discountRate = BigDecimal.ZERO;

        if (originalAmount.compareTo(DISCOUNT_LEVEL3) >= 0) {
            discountRate = DISCOUNT_RATE_LEVEL3;
        } else if (originalAmount.compareTo(DISCOUNT_LEVEL2) >= 0) {
            discountRate = DISCOUNT_RATE_LEVEL2;
        } else if (originalAmount.compareTo(DISCOUNT_LEVEL1) >= 0) {
            discountRate = DISCOUNT_RATE_LEVEL1;
        }

        BigDecimal discountAmount = originalAmount
                .multiply(discountRate)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal finalAmount = originalAmount
                .subtract(discountAmount);

        BigDecimal discountPercentage = discountRate
                .multiply(new BigDecimal("100"));

        System.out.printf("===== PURCHASE SUMMARY =====%n" +
                "Original amount: R$  %.2f%n" +
                "Discount rate: %.2f%%%n" +
                "Discount amount: R$  %.2f%n" +
                "Final amount: R$  %.2f%n", originalAmount, discountPercentage, discountAmount, finalAmount);

        sc.close();
    }
}
