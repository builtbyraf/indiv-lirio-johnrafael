package com.joysistvi.s10.activity;

import java.util.Arrays;
import java.util.Scanner;

public class StringMethods_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String rawName = scanner.nextLine();
        String name = rawName.trim();

        System.out.print("Enter your course: ");
        String rawCourse = scanner.nextLine();
        String course = rawCourse.trim();

        System.out.print("Enter your student ID: ");
        int studentId = scanner.nextInt();

        System.out.print("Enter your class year: ");
        int classYear = scanner.nextInt();

        String classText = "Class of " + classYear;
        String studentInfo = name + " | " + course + " | "
                + studentId + " | " + classText;

        System.out.println();
        System.out.println("Student Information: [" + studentInfo + "]");
        System.out.println();

        System.out.println("=== 1. trim() ===");
        System.out.println("Code    : rawName.trim() and rawCourse.trim()");
        System.out.println("Original Name   : [" + rawName + "]");
        System.out.println("Cleaned Name    : [" + name + "]");
        System.out.println("Original Course : [" + rawCourse + "]");
        System.out.println("Cleaned Course  : [" + course + "]");
        System.out.println("What it does: Removes leading and trailing spaces from user input.");
        System.out.println();

        System.out.println("=== 2. contains() ===");
        System.out.println("Code    : studentInfo.contains(course)");
        System.out.println("Result  : " + studentInfo.contains(course));
        System.out.println("What it does: Checks whether the student information contains the entered course.");
        System.out.println();

        System.out.println("=== 3. startsWith() ===");
        System.out.println("Code    : studentInfo.startsWith(name)");
        System.out.println("Result  : " + studentInfo.startsWith(name));
        System.out.println("What it does: Checks whether the student information starts with the entered name.");
        System.out.println();

        System.out.println("=== 4. endsWith() ===");
        System.out.println("Code    : studentInfo.endsWith(classText)");
        System.out.println("Result  : " + studentInfo.endsWith(classText));
        System.out.println("What it does: Checks whether the student information ends with the class year.");
        System.out.println();

        System.out.println("=== 5. indexOf() ===");
        System.out.println("Code    : studentInfo.indexOf(\"|\")");
        System.out.println("Result  : " + studentInfo.indexOf("|"));
        System.out.println("What it does: Finds the position of the first separator in the student information.");
        System.out.println();

        String readableInfo = studentInfo.replace(" | ", " - ");
        System.out.println("=== 6. replace() ===");
        System.out.println("Code    : studentInfo.replace(\" | \", \" - \")");
        System.out.println("Result  : " + readableInfo);
        System.out.println("What it does: Replaces every vertical bar separator with a dash.");
        System.out.println();

        char[] letters = course.toCharArray();
        System.out.println("=== 7. toCharArray() ===");
        System.out.println("Code    : course.toCharArray()");
        System.out.println("Result  : " + Arrays.toString(letters));
        System.out.println("What it does: Converts the course String into an array of characters.");
        System.out.println();

        String idText = String.valueOf(studentId);
        System.out.println("=== 8. String.valueOf() ===");
        System.out.println("Code    : String.valueOf(studentId)");
        System.out.println("Result  : " + idText);
        System.out.println("What it does: Converts the integer student ID into a String.");

        scanner.close();
    }
}
