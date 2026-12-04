package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 24;
        String remark = "";

        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        if (age < 0 || age > 100){
            System.out.println("Invalid Age");
            System.out.println("=========================================");
            return;
        }

        if (age >= 60){
            remark = "Senior";
        } else if (age >= 30){
            remark = "Adult";
        } else if (age >= 20){
            remark = "Young Adult";
        } else if (age >= 13){
            remark = "Teenager";
        } else if (age >= 3){
            remark = "Child";
        } else {
            remark = "Baby";
        }

        System.out.println("Age      : " + age);
        System.out.println("Category : " + remark);
        System.out.println("=========================================");
    }
}
