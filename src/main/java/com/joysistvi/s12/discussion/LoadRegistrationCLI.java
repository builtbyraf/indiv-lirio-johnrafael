package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        dialUssdCode();
    }

    static void dialUssdCode() {
        clearScreen();
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    static void promptMainMenu() {
        boolean running = true;

        while (running) {
            clearScreen();
            System.out.println();
            System.out.println("        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int mainChoice = getInput("Enter a choice: ");

            switch (mainChoice) {
                case 1 -> running = !goPlusPromo();
                case 2 -> running = !goPromo();
                case 3 -> running = !goExtraPromo();
                case 4 -> running = !unli5GPromo();
                case 5 -> running = !allNetPromo();
                case 0 -> running = false;
                default -> invalidChoice();
            }
        }
    }

    static boolean goPlusPromo() {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            switch (getInput("Enter a choice: ")) {
                case 1 -> { promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB"); return true; }
                case 2 -> { promoDetailsMenu("Go+129", "Get 16 GB for all sites + 16GB"); return true; }
                case 3 -> { promoDetailsMenu("Go+149", "Get 32 GB for all sites + 32GB"); return true; }
                case 4 -> { return false; }
                case 0 -> { return true; }
                default -> invalidChoice();
            }
        }
    }

    static boolean goPromo() {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            switch (getInput("Enter a choice: ")) {
                case 1 -> { promoDetailsMenu("Go50", "Get 5 GB for all sites + 3GB"); return true; }
                case 2 -> { promoDetailsMenu("Go90", "Get 8 GB for all sites + 5GB"); return true; }
                case 3 -> { promoDetailsMenu("Go120", "Get 12 GB for all sites + 8GB"); return true; }
                case 4 -> { return false; }
                case 0 -> { return true; }
                default -> invalidChoice();
            }
        }
    }

    static boolean goExtraPromo() {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            switch (getInput("Enter a choice: ")) {
                case 1 -> { promoDetailsMenu("GoEXTRA99", "Get 8 GB for all sites + GoEXTRA perks"); return true; }
                case 2 -> { promoDetailsMenu("GoEXTRA129", "Get 12 GB for all sites + GoEXTRA perks"); return true; }
                case 3 -> { promoDetailsMenu("GoEXTRA149", "Get 16 GB for all sites + GoEXTRA perks"); return true; }
                case 4 -> { return false; }
                case 0 -> { return true; }
                default -> invalidChoice();
            }
        }
    }

    static boolean unli5GPromo() {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            switch (getInput("Enter a choice: ")) {
                case 1 -> { promoDetailsMenu("UNLI 5G 99", "Get unlimited 5G data for 7 days"); return true; }
                case 2 -> { promoDetailsMenu("UNLI 5G 149", "Get unlimited 5G data for 15 days"); return true; }
                case 3 -> { promoDetailsMenu("UNLI 5G 199", "Get unlimited 5G data for 30 days"); return true; }
                case 4 -> { return false; }
                case 0 -> { return true; }
                default -> invalidChoice();
            }
        }
    }

    static boolean allNetPromo() {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            switch (getInput("Enter a choice: ")) {
                case 1 -> { promoDetailsMenu("ALLNET99", "Get all-network data, calls, and texts"); return true; }
                case 2 -> { promoDetailsMenu("ALLNET149", "Get more all-network data, calls, and texts"); return true; }
                case 3 -> { promoDetailsMenu("ALLNET199", "Get the biggest all-network bundle"); return true; }
                case 4 -> { return false; }
                case 0 -> { return true; }
                default -> invalidChoice();
            }
        }
    }

    static void promoDetailsMenu(String selectedPromo, String description) {
        while (true) {
            clearScreen();
            System.out.println();
            System.out.println("        *** " + selectedPromo + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int actionChoice = getInput("Enter a choice: ");

            if (actionChoice == 1) {
                System.out.println();
                System.out.println("You are now subscribed to " + selectedPromo);
                return;
            } else if (actionChoice == 2) {
                return;
            } else {
                invalidChoice();
            }
        }
    }

    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void invalidChoice() {
        System.out.println("Invalid choice. Please select from the menu.");
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
}