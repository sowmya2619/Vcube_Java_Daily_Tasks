package com.logicalstatements.switchcase;

import java.util.Scanner;

public class StudentGrade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student grade: ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {
            case 'O':
            		System.out.println("Out Standing");
            		break;

            case 'A':
                System.out.println("Excellent");
                break;

            case 'B':
                System.out.println("Very Good");
                break;

            case 'C':
                System.out.println("Good");
                break;

            case 'D':
                System.out.println("Pass");
                break;

            case 'F':
                System.out.println("Fail");
                break;

            default:
                System.out.println("Invalid Grade");
        }

        sc.close();
    }
}
