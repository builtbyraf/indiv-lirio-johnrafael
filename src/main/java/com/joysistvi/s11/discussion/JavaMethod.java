package com.joysistvi.s11.discussion;

public class JavaMethod {

    public static void main(String[] args) {
        greet("Winter", 22, true);
        int answer = sum(22,15, 13);
        System.out.println(answer);
    }

    static void greet(String name, int age, boolean isActive){
        print("Hello, " + name + "!");
    }

    static void print(String wordToPrint){
        System.out.println(wordToPrint);
    }

    static int sum(int a, int b, int c){
        return a + b + c;
    }
}


