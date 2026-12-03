package com.joysistvi.s03.activity;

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
        System.out.println("Total Income      : " + income);
        System.out.println("-----------------------------------------");
        System.out.println("Food Allowance    : " + foodPercent + "%");
        System.out.println("Transportation    : " + transportPercent + "%");
        System.out.println("Rent              : " + rentPercent + "%");
        System.out.println("Utility Bill      : " + utilityPercent + "%");
        System.out.println("-----------------------------------------");
        System.out.println("Remaining Balance : " + remainingBalance);
        System.out.println("=========================================");
    }
}
