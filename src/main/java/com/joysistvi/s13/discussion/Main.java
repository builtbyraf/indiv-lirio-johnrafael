package com.joysistvi.s13.discussion;

public class Main {
    public static void main(String[] args) {

        Ballpen ballpen = new Ballpen("Pilot", "Blue", 0.5, 15);
        Ballpen ballpen2 = new Ballpen("Panda", "Red", 0.3);
        System.out.println(ballpen);
        System.out.println();
        System.out.println(ballpen2);

//        Ballpen ballpen = new Ballpen();
//        ballpen.setBrand("HBW");
//        ballpen.setColor("Black");
//        ballpen.setPointSize(0.2);
//        ballpen.setWeightInGrams(15);

//        System.out.println("===============================");
//        System.out.println("   Ballpen Information Program");
//        System.out.println("===============================");
//        System.out.println("Brand          : " + ballpen.getBrand());
//        System.out.println("Color          : " + ballpen.getColor());
//        System.out.println("Point Size     : " + ballpen.getPointSize() + " mm");
//        System.out.println("Weight         : " + ballpen.getWeightInGrams() + " g");
//        System.out.println("-------------------------------");
    }
}