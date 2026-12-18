package com.nogueira;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Payroll {

    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.08");
    private static final BigDecimal MINUTES_PER_HOUR = new BigDecimal("60");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Nome do Funcionário: ");
        String employeeName = sc.nextLine();

        System.out.print("Horas Trabalhadas(Em minutos) : ");
        int totalMinutesWorked = sc.nextInt();

        System.out.print("Valor da hora: ");
        BigDecimal hourlyRate = sc.nextBigDecimal();

        //Regra de negocio
        BigDecimal grossSalary = hourlyRate
                .multiply(BigDecimal.valueOf(totalMinutesWorked))
                .divide(MINUTES_PER_HOUR, 2 ,RoundingMode.HALF_UP);

        BigDecimal discountAmount = grossSalary
                .multiply(DISCOUNT_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal netSalary = grossSalary.subtract(discountAmount);

        System.out.printf("==== PAYROLL ====%n" +
                          "Employee: %s%n" +
                          "Gross salary: R$ %.2f%n" +
                          "Discount: R$ %.2f%n" +
                          "Net Salary: R$ %.2f%n",employeeName, grossSalary, discountAmount, netSalary);

        sc.close();
    }
}
