package com.joysistvi.s18.discussion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListColor {

    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");

        colors.addFirst("Black");
        colors.addLast("Violet");
        colors.removeLast();
        colors.removeFirst();
        String firstColor = colors.getFirst();
        String lastColor = colors.getLast();


        System.out.println(firstColor);
        System.out.println(lastColor);

    }
}
