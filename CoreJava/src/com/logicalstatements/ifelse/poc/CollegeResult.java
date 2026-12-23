package com.logicalstatements.ifelse.poc;
import java.util.Scanner;

public class CollegeResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student name: ");
        String name = sc.nextLine();

        System.out.print("Attendance percentage: ");
        double attendance = sc.nextDouble();

        if (attendance >= 75 && attendance <= 100) {
            System.out.print("Java marks: ");
            int java = sc.nextInt();

            System.out.print("Python marks: ");
            int python = sc.nextInt();

            System.out.print("Database marks: ");
            int db = sc.nextInt();

            if (java >= 0 && java <= 100 &&
                python >= 0 && python <= 100 &&
                db >= 0 && db <= 100) {

                if (java >= 35 && python >= 35 && db >= 35) {
                    int total = java + python + db;
                    double average = total / 3.0;

                    System.out.println("Student: " + name);
                    System.out.println("Total: " + total);
                    System.out.println("Average: " + average);
                    System.out.println("Result: PASS");

                    if (average >= 90) {
                        System.out.println("Grade: A+");
                    } else if (average >= 80) {
                        System.out.println("Grade: A");
                    } else if (average >= 70) {
                        System.out.println("Grade: B");
                    } else if (average >= 60) {
                        System.out.println("Grade: C");
                    } else {
                        System.out.println("Grade: D");
                    }
                } else {
                    System.out.println("Result: FAIL - One or more subjects failed");
                }
            } else {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
            }
        } else if (attendance >= 0 && attendance < 75) {
            System.out.println("Not eligible due to attendance shortage.");
        } else {
            System.out.println("Invalid attendance percentage.");
        }

        sc.close();
    }
}