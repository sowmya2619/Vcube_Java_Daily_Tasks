package com.logicalstatements.switchcase;

import java.util.Scanner;

public class VowelConsonant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        switch (ch) {

            case 'a','e','i','o','u','A','E','I','O','U':
                System.out.println("Vowel");
                break;

            default:
                if ((ch >= 'a' && ch <= 'z') ||
                    (ch >= 'A' && ch <= 'Z')) {
                    System.out.println("Consonant");
                }
                else {
                    System.out.println("Invalid Character");
                }
        }

        sc.close();
    }
}
