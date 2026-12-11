package com.joysistvi.s12.discussion;
import java.util.Scanner;
public class Parsing {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
//        int number =  123;
//
//        String newNumber = String.valueOf(number);
//        System.out.println((newNumber));
//        //System.out.println(newNumber instanceof String);
//
//        String num = "123";
//
//        int newNum = Integer.parseInt(num);
//        System.out.println(newNum);

        getInput("Enter choice: ");

    }

    static int getInput(String prompt){
        while(true){
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (Exception e){
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }
}
