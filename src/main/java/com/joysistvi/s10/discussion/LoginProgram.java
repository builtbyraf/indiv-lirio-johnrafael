package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "liriojohnrafael12@gmail.com";
        String registeredPassword = "rafael123";

        int maxAttempts = 3;
        int attempts = 0;

        System.out.println("┌────────────────────────────────────┐");
        System.out.println("│           CODEGO SIGN IN           │");
        System.out.println("└────────────────────────────────────┘");

        while (attempts < maxAttempts) {
            System.out.print("\nEmail    : ");
            String email = scanner.nextLine();

            System.out.print("Password : ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("\n✔ Welcome back to CodeGo!");
                break;
            } else {
                attempts++;
                int remaining = maxAttempts - attempts;

                if (remaining > 0) {
                    String word = (remaining == 1) ? "attempt" : "attempts";
                    System.out.println("✖ Invalid email or password (" + remaining + " " + word + " left)");
                } else {
                    System.out.println("\n■ Too many failed attempts. Please try again later.");
                }
            }
        }

        scanner.close();
    }
}