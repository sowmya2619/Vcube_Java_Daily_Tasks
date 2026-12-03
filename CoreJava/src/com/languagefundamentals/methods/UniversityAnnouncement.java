package com.languagefundamentals.methods;

import java.util.Scanner;

public class UniversityAnnouncement {

    static void collegeName(String college) {
        System.out.println("College Name: " + college);
    }

    static void examDate(String date) {
        System.out.println("Exam Date: " + date);
    }

    static void examInstructions(String instructions) {
        System.out.println("Exam Instructions: " + instructions);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter College Name: ");
        String college = sc.nextLine();

        System.out.print("Enter Exam Date: ");
        String date = sc.nextLine();

        System.out.print("Enter Exam Instructions: ");
        String instructions = sc.nextLine();

        UniversityAnnouncement.collegeName(college);
        UniversityAnnouncement.examDate(date);
        UniversityAnnouncement.examInstructions(instructions);

        sc.close();
    }
}