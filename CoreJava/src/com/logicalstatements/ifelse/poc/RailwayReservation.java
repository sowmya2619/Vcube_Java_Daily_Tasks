package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Passenger name: ");
        String name = sc.nextLine();

        System.out.print("Passenger age: ");
        int age = sc.nextInt();

        if (age > 0 && age <= 110) {
            System.out.println("1. Sleeper - Rs.500");
            System.out.println("2. AC 3 Tier - Rs.1000");
            System.out.println("3. AC 2 Tier - Rs.1500");

            System.out.print("Select class: ");
            int travelClass = sc.nextInt();

            if (travelClass >= 1 && travelClass <= 3) {
                double fare = 0;

                if (travelClass == 1) {
                    fare = 500;
                } else if (travelClass == 2) {
                    fare = 1000;
                } else {
                    fare = 1500;
                }

                System.out.print("Seats available? (true/false): ");
                boolean available = sc.nextBoolean();

                if (available) {
                    double discount = 0;

                    if (age < 5) {
                        discount = fare;
                    } else if (age >= 60) {
                        discount = fare * 0.40;
                    }

                    double total = fare - discount;

                    System.out.println("1. UPI\n2. Card\n3. Net Banking");
                    System.out.print("Payment option: ");
                    int payment = sc.nextInt();

                    if (payment >= 1 && payment <= 3) {
                        System.out.println("\n--- TICKET CONFIRMED ---");
                        System.out.println("Passenger: " + name);
                        System.out.println("Original fare: Rs." + fare);
                        System.out.println("Discount: Rs." + discount);
                        System.out.println("Final fare: Rs." + total);
                    } else {
                        System.out.println("Invalid payment option");
                    }
                } else {
                    System.out.println("Seats unavailable");
                }
            } else {
                System.out.println("Invalid class selection");
            }
        } else {
            System.out.println("Invalid passenger age");
        }

        sc.close();
    }
}
