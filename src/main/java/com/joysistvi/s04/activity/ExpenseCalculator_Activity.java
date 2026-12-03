package com.joysistvi.s04.activity;

public class ExpenseCalculator_Activity {

    public static void main(String[] args) {

        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double foodPercent = (foodAllowance / income) * 100;
        double transportPercent = (transportation / income) * 100;
        double rentPercent = (rent / income) * 100;
        double utilityPercent = (utilityBill / income) * 100;

        double totalExpenses = foodAllowance + transportation + rent + utilityBill;
        double remainingBalance = income - totalExpenses;

        System.out.println("=========================================");
        System.out.println("      MONTHLY EXPENSE BREAKDOWN          ");
        System.out.println("=========================================");
        System.out.printf("Total Income      : %.2f%n", income);
        System.out.println("-----------------------------------------");
        System.out.printf("Food Allowance    : %.1f%%%n", foodPercent);
        System.out.printf("Transportation    : %.1f%%%n", transportPercent);
        System.out.printf("Rent              : %.1f%%%n", rentPercent);
        System.out.printf("Utility Bill      : %.1f%%%n", utilityPercent);
        System.out.println("-----------------------------------------");
        System.out.printf("Total Expenses    : %.2f%n", totalExpenses);
        System.out.printf("Remaining Balance : %.2f%n", remainingBalance);
        System.out.println("=========================================");
    }
}
