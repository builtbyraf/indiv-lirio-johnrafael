package com.joysistvi.s14.activity;

public class Main {

    public static void main(String[] args) {

        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Marker marker = new Marker("Pentel", "Red", 35.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("==========================");
        System.out.println("         BALLPEN          ");
        System.out.println("==========================");
        System.out.println(ballpen);   // calls Ballpen's toString()
        ballpen.write();               // calls Ballpen's write()
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("          MARKER          ");
        System.out.println("==========================");
        System.out.println(marker);
        marker.write();
        System.out.println("--------------------------");
        System.out.println();

        System.out.println("==========================");
        System.out.println("          PENCIL          ");
        System.out.println("==========================");
        System.out.println(pencil);
        pencil.write();
        System.out.println("--------------------------");
    }
}