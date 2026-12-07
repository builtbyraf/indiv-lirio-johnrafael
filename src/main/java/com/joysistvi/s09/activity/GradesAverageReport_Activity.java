package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = scanner.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        String[] subjects = new String[subjectCount];
        String[] students = new String[studentCount];
        int[][] grades = new int[studentCount][subjectCount];

        System.out.println();
        System.out.println("Enter subject names:");
        for (int s = 0; s < subjectCount; s++) {
            System.out.print("Subject " + (s + 1) + ": ");
            subjects[s] = scanner.nextLine();
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.println();
            System.out.print("Name of Student " + (i + 1) + ": ");
            students[i] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");
            for (int s = 0; s < subjectCount; s++) {
                System.out.print(subjects[s] + ": ");
                grades[i][s] = scanner.nextInt();
            }
            scanner.nextLine();
        }

        String line = "";
        for (int c = 0; c < subjectCount + 2; c++) {
            line = line + "+--------------";
        }
        line = line + "+";

        System.out.println();
        System.out.println("Grades Report");
        System.out.println(line);

        System.out.printf("| %-12s ", "Student");
        for (int s = 0; s < subjectCount; s++) {
            System.out.printf("| %-12s ", subjects[s]);
        }
        System.out.printf("| %-12s |%n", "Average");

        System.out.println(line);

        for (int i = 0; i < studentCount; i++) {
            System.out.printf("| %-12s ", students[i]);

            int sum = 0;
            for (int s = 0; s < subjectCount; s++) {
                System.out.printf("| %-12d ", grades[i][s]);
                sum = sum + grades[i][s];
            }

            double average = (double) sum / subjectCount;
            System.out.printf("| %-12.2f |%n", average);
        }

        System.out.println(line);

        scanner.close();
    }
}