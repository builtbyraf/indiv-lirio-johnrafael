package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {

        boolean isGraduated = true;
        byte age = 22;
        short birthYear = 2004;
        int studentId = 202210270;
        long contactNumber = 9212287807L;
        float heightInMeters = 1.65F;
        float weightInKg = 66.50F;
        double generalAverage = 1.57;
        char section = 'B';
        String studentName = "John Rafael Lirio";
        String courseProgram = "Bachelor of Science in Computer Science";

        System.out.println("=======================================================");
        System.out.println("             JAVA DATA TYPES ACTIVITY");
        System.out.println("=======================================================");
        System.out.println("Name: " + studentName);
        System.out.println("Section: " + section);
        System.out.println("Student ID: " + studentId);
        System.out.println("Age: " + age);
        System.out.println("Birth Year: " + birthYear);
        System.out.printf("Height(meters): %.2f m%n", heightInMeters);
        System.out.printf("Weight(kg): %.2f kg%n", weightInKg);
        System.out.println("Contact Number: 63" + contactNumber);
        System.out.println("Course Program: " + courseProgram);
        System.out.printf("General Average: %.2f%n", generalAverage);
        System.out.println("Already Graduated: " + isGraduated);
        System.out.println("=======================================================");

    }
}
