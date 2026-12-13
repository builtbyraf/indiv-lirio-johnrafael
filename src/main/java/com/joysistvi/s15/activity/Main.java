package com.joysistvi.s15.activity;

public class Main {

    public static void main(String[] args) {

        // Pen references holding different actual objects
        Pen pen = new Pen("Generic", "Blue", 18.0);
        Pen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Pen marker = new Marker("Pentel", "Red", 35.0, true);
        Pen pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        // Pen
        System.out.println("==========================");
        System.out.println("           PEN            ");
        System.out.println("==========================");
        testPen(pen);
        System.out.println("--------------------------");
        System.out.println();

        // Ballpen
        System.out.println("==========================");
        System.out.println("         BALLPEN          ");
        System.out.println("==========================");
        testPen(ballpen);
        System.out.println("--------------------------");
        System.out.println();

        // Marker
        System.out.println("==========================");
        System.out.println("          MARKER          ");
        System.out.println("==========================");
        testPen(marker);
        System.out.println("--------------------------");
        System.out.println();

        // Pencil
        System.out.println("==========================");
        System.out.println("          PENCIL          ");
        System.out.println("==========================");
        testPen(pencil);
        System.out.println("--------------------------");
        System.out.println();

        // Overloading: same method name, different parameters
        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        System.out.println("==========================");
        System.out.println("       OVERLOADING        ");
        System.out.println("==========================");
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
        System.out.println("--------------------------");
    }

    // Runtime polymorphism: the actual object decides which method runs
    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();
    }
}