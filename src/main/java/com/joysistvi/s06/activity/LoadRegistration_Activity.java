package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistration_Activity {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dial *143# to access Globe Services");
        String code;
        do {
            System.out.print("Enter USSD Code: ");
            code = scanner.nextLine().trim();
            if (!code.equals("*143#")) {
                System.out.println("Invalid USSD code. Please try again.");
            }
        } while (!code.equals("*143#"));

        System.out.println();
        System.out.println("        * Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");
        int category = scanner.nextInt();

        String promoName = "";
        String detail = "";

        switch (category) {
            case 1 -> {
                System.out.println();
                System.out.println("        *** Go+ Promos ***");
                System.out.println("    [1] Go+99");
                System.out.println("    [2] Go+129");
                System.out.println("    [3] Go+149");
                System.out.print("Enter a choice: ");
                int promo = scanner.nextInt();
                switch (promo) {
                    case 1 -> { promoName = "Go+99";  detail = "Get 8 GB for all sites + 8GB"; }
                    case 2 -> { promoName = "Go+129"; detail = "Get 12 GB for all sites + 12GB"; }
                    case 3 -> { promoName = "Go+149"; detail = "Get 16 GB for all sites + 16GB"; }
                    default -> { System.out.println("Invalid choice"); return; }
                }
            }
            case 2 -> {
                System.out.println();
                System.out.println("        *** Go Promos ***");
                System.out.println("    [1] Go50");
                System.out.println("    [2] Go90");
                System.out.println("    [3] Go120");
                System.out.print("Enter a choice: ");
                int promo = scanner.nextInt();
                switch (promo) {
                    case 1 -> { promoName = "Go50";  detail = "Get 2 GB for all sites"; }
                    case 2 -> { promoName = "Go90";  detail = "Get 5 GB for all sites"; }
                    case 3 -> { promoName = "Go120"; detail = "Get 8 GB for all sites"; }
                    default -> { System.out.println("Invalid choice"); return; }
                }
            }
            case 3 -> {
                System.out.println();
                System.out.println("        *** GoEXTRA Promos ***");
                System.out.println("    [1] GoEXTRA99");
                System.out.println("    [2] GoEXTRA129");
                System.out.println("    [3] GoEXTRA149");
                System.out.print("Enter a choice: ");
                int promo = scanner.nextInt();
                switch (promo) {
                    case 1 -> { promoName = "GoEXTRA99";  detail = "Get 8 GB for all sites + GoEXTRA perks"; }
                    case 2 -> { promoName = "GoEXTRA129"; detail = "Get 12 GB for all sites + GoEXTRA perks"; }
                    case 3 -> { promoName = "GoEXTRA149"; detail = "Get 16 GB for all sites + GoEXTRA perks"; }
                    default -> { System.out.println("Invalid choice"); return; }
                }
            }
            case 4 -> {
                System.out.println();
                System.out.println("        *** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G 99");
                System.out.println("    [2] UNLI 5G 149");
                System.out.println("    [3] UNLI 5G 199");
                System.out.print("Enter a choice: ");
                int promo = scanner.nextInt();
                switch (promo) {
                    case 1 -> { promoName = "UNLI 5G 99";  detail = "Get unlimited 5G data for 7 days"; }
                    case 2 -> { promoName = "UNLI 5G 149"; detail = "Get unlimited 5G data for 15 days"; }
                    case 3 -> { promoName = "UNLI 5G 199"; detail = "Get unlimited 5G data for 30 days"; }
                    default -> { System.out.println("Invalid choice"); return; }
                }
            }
            case 5 -> {
                System.out.println();
                System.out.println("        *** ALLNET Promos ***");
                System.out.println("    [1] ALLNET99");
                System.out.println("    [2] ALLNET149");
                System.out.println("    [3] ALLNET199");
                System.out.print("Enter a choice: ");
                int promo = scanner.nextInt();
                switch (promo) {
                    case 1 -> { promoName = "ALLNET99";  detail = "Get all-network data, calls, and texts"; }
                    case 2 -> { promoName = "ALLNET149"; detail = "Get more all-network data, calls, and texts"; }
                    case 3 -> { promoName = "ALLNET199"; detail = "Get the biggest all-network bundle"; }
                    default -> { System.out.println("Invalid choice"); return; }
                }
            }
            default -> {
                System.out.println("Invalid choice");
                return;
            }
        }
        
        System.out.println();
        System.out.println("        *** " + promoName + " Promo ***");
        System.out.println("-> " + detail);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");
        int action = scanner.nextInt();

        switch (action) {
            case 1 -> {
                System.out.println();
                System.out.println("You are now subscribed to " + promoName);
            }
            case 2 -> { }
            default -> System.out.println("Invalid choice");
        }

        scanner.close();
    }
}
