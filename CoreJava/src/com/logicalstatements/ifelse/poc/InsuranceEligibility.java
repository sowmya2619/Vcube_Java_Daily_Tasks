package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

public class InsuranceEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Applicant name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        if (age >= 18 && age <= 65) {
            System.out.print("Annual income: ");
            double income = sc.nextDouble();

            if (income >= 200000) {
                System.out.print("Do you have a serious medical condition? (true/false): ");
                boolean medical = sc.nextBoolean();

                if (!medical) {
                    System.out.println("1. Life Insurance");
                    System.out.println("2. Health Insurance");
                    System.out.println("3. Accident Insurance");

                    System.out.print("Select policy: ");
                    int policy = sc.nextInt();

                    if (policy >= 1 && policy <= 3) {
                        double premium = 0;

                        if (policy == 1) {
                            premium = 12000;
                        } else if (policy == 2) {
                            premium = 8000;
                        } else {
                            premium = 5000;
                        }

                        if (age >= 50) {
                            premium = premium + premium * 0.30;
                        } else if (age >= 35) {
                            premium = premium + premium * 0.15;
                        }

                        System.out.println("Applicant: " + name);
                        System.out.println("Policy eligible for application");
                        System.out.println("Estimated annual premium: Rs." + premium);
                    } else {
                        System.out.println("Invalid policy selection");
                    }
                } else {
                    System.out.println("Additional medical assessment required");
                }
            } else {
                System.out.println("Income does not meet the sample eligibility requirement");
            }
        } else {
            System.out.println("Applicant is outside the sample age eligibility range");
        }

        sc.close();
    }
}
