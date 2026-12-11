package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {
        System.out.println("--- Daily Coffee Shop Report ---\n");

        double registerDifference = -50.50;
        double shortage = Math.abs(registerDifference);
        System.out.println("1. Math.abs(" + registerDifference + ") = " + shortage);
        System.out.println("   Register difference is " + registerDifference + ", so the actual cash shortage is " + shortage + " pesos.\n");

        int amSales = 120;
        int pmSales = 185;
        int peakShift = Math.max(amSales, pmSales);
        System.out.println("2. Math.max(" + amSales + ", " + pmSales + ") = " + peakShift);
        System.out.println("   Compares morning (" + amSales + ") and afternoon (" + pmSales + ") sales. Busiest shift had " + peakShift + " cups sold.\n");

        double supplierA = 98.50;
        double supplierB = 92.75;
        double bestPrice = Math.min(supplierA, supplierB);
        System.out.println("3. Math.min(" + supplierA + ", " + supplierB + ") = " + bestPrice);
        System.out.println("   Cheaper milk supplier costs " + bestPrice + " pesos/L (saves " + (supplierA - bestPrice) + " pesos per liter).\n");

        double savings = 50000;
        double rate = 1.05;
        int yrs = 3;
        double totalGrowth = Math.pow(rate, yrs);
        System.out.printf("4. Math.pow(%.2f, %d) = %.4f\n", rate, yrs, totalGrowth);
        System.out.printf("   50,000 pesos at 5%% yearly interest grows to %.2f pesos in %d years.\n\n", (savings * totalGrowth), yrs);

        double floorArea = 64;
        double sideLength = Math.sqrt(floorArea);
        System.out.println("5. Math.sqrt(" + floorArea + ") = " + sideLength);
        System.out.println("   For a " + floorArea + " sq. meter square room, each wall is " + sideLength + " meters long.\n");

        double averageCustomer = 27.6;
        long wholeCustomer = Math.round(averageCustomer);
        System.out.println("6. Math.round(" + averageCustomer + ") = " + wholeCustomer);
        System.out.println("   Rounds average hourly customers (" + averageCustomer + ") to the nearest whole person: " + wholeCustomer + ".\n");

        double neededBeans = 14.2;
        double bagsToOrder = Math.ceil(neededBeans);
        System.out.println("7. Math.ceil(" + neededBeans + ") = " + bagsToOrder);
        System.out.println("   Since beans come in 1kg bags, we round up " + neededBeans + " kg and order " + (int) bagsToOrder + " bags.\n");

        double syrup = 1000;
        double perDrink = 30;
        double exact = syrup / perDrink;
        double fullDrinks = Math.floor(exact);
        System.out.printf("8. Math.floor(%.2f) = %.0f\n", exact, fullDrinks);
        System.out.println("   1000ml syrup at 30ml per drink gives " + (int) fullDrinks + " full servings (ignores leftover).\n");

        double randomValue = Math.random();
        System.out.println("9. Math.random() = " + randomValue);
        System.out.println("   Generates a random decimal from 0.0 (included) up to 1.0 (not included).");
        System.out.println("   In range? " + (randomValue >= 0.0 && randomValue < 1.0));
        if (randomValue < 0.10) {
            System.out.println("   Lucky customer promo: 10% chance, and this customer wins a free drink!\n");
        } else {
            System.out.println("   Lucky customer promo: 10% chance, and this customer did not win this time.\n");
        }

        double members = 200;
        double x = 0.05 * 6;
        double expFactor = Math.exp(x);
        System.out.printf("10. Math.exp(%.2f) = %.4f\n", x, expFactor);
        System.out.println("   With continuous 5% growth over 6 months, 200 members reach roughly " + Math.round(members * expFactor) + " members.");
    }
}