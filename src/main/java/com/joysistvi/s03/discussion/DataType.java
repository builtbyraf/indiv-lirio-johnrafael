package com.joysistvi.s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'M';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_000000L;
        float price = 10.56789F;
        double price2 = 69.47829749;
        String firstName = "John Rafael";
        String lastName = "Lirio";

        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(lastName + ", " + firstName + " " + middleInitial + '.');

    }
}
