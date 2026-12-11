package com.joysistvi.s12.discussion;

public class Casting {
    public static void main(String[] args) {
        casting();
    }

    static void casting() {
        //upcasting
        int x = 10;

        double y = x;
        System.out.println(y);

        //downcasting
        double num = 10.9;

        int num2 = (int) num;
        System.out.println(num2);
    }
}
