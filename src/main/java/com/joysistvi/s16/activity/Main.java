package com.joysistvi.s16.activity;

public class Main {

    public static void main(String[] args) {

        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Marker marker = new Marker("Pentel", "Red", 35.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("==========================");
        System.out.println("     TESTPEN: BALLPEN     ");
        System.out.println("==========================");
        testPen(ballpen);
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("     TESTPEN: MARKER      ");
        System.out.println("==========================");
        testPen(marker);
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("     TESTPEN: PENCIL      ");
        System.out.println("==========================");
        testPen(pencil);
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("      TESTREFILLABLE      ");
        System.out.println("==========================");
        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("      TESTCLICKABLE       ");
        System.out.println("==========================");
        testClickable(ballpen);
        System.out.println("--------------------------");
        System.out.println();

        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        System.out.println("==========================");
        System.out.println("       OVERLOADING        ");
        System.out.println("==========================");
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
        System.out.println("--------------------------");
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    public static void testClickable(Clickable clickable) {
        clickable.click();
    }
}