
package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

public class Naukari {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        if (age >= 18 && age <= 35) {

            System.out.println("Eligible for profile creation!");

            System.out.println("Enter your Higher Qualification:");
            String qualification = sc.next();

            if (qualification.equalsIgnoreCase("B.Tech") ||
                qualification.equalsIgnoreCase("B.E")) {

                System.out.println("Qualification matched!");

                System.out.println("Enter Percentage:");
                double percentage = sc.nextDouble();

                if (percentage >= 60 && percentage <= 100) {

                    System.out.println("Percentage verified!");

                    System.out.println("Enter Year of Passing:");
                    int year = sc.nextInt();

                    if (year >= 2023 && year <= 2026) {

                        System.out.println("Passing year verified!");

                        System.out.println("Enter Branch:");
                        String branch = sc.next();

                        if (branch.equalsIgnoreCase("CSE") ||
                            branch.equalsIgnoreCase("AIML") ||
                            branch.equalsIgnoreCase("DS") ||
                            branch.equalsIgnoreCase("IT") ||
                            branch.equalsIgnoreCase("BC")) {

                            System.out.println("Branch verified!");

                            System.out.println("Enter Technical Skill:");
                            String skill = sc.next();

                            if (skill.equalsIgnoreCase("Java") ||
                                skill.equalsIgnoreCase("Python") ||
                                skill.equalsIgnoreCase("WebDevelopment") ||
                                skill.equalsIgnoreCase("AI")) {

                                System.out.println("Technical skill verified!");

                                System.out.println("Enter Experience:");
                                int exp = sc.nextInt();

                                if (exp >= 0 && exp <= 2) {

                                    System.out.println("Experience verified!");

                                    System.out.println("Enter Preferred Location:");
                                    String loc = sc.next();

                                    if (loc.equalsIgnoreCase("Hyderabad") ||
                                        loc.equalsIgnoreCase("Bangalore")) {

                                        System.out.println(
                                            "Congratulations! You are eligible to apply.");

                                    } else {
                                        System.out.println(
                                            "Jobs unavailable in your preferred location.");
                                    }

                                } else {
                                    System.out.println(
                                        "Experience criteria not satisfied.");
                                }

                            } else {
                                System.out.println("Required technical skills missing.");
                            }

                        } else {
                            System.out.println("Branch criteria not satisfied.");
                        }

                    } else {
                        System.out.println("Batch is not eligible.");
                    }

                } else {
                    System.out.println("Minimum 60% and maximum 100% required.");
                }

            } else {
                System.out.println("Required qualification not satisfied.");
            }

        } else {
            System.out.println("Age criteria not satisfied.");
        }

        sc.close();
    }
}
