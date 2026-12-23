package com.logicalstatements.ifelse.poc;
import java.util.Scanner;

public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Customer name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        if (age >= 18 && age <= 100) {
            System.out.println("1. Bike - Rs.500/day");
            System.out.println("2. Car - Rs.1500/day");
            System.out.println("3. SUV - Rs.2500/day");

            System.out.print("Select vehicle: ");
            int vehicle = sc.nextInt();

            if (vehicle >= 1 && vehicle <= 3) {
                double rate = 0;

                if (vehicle == 1) rate = 500;
                else if (vehicle == 2) rate = 1500;
                else rate = 2500;

                System.out.print("Number of rental days: ");
                int days = sc.nextInt();

                if (days > 0 && days <= 30) {
                    System.out.print("Do you have a valid driving licence? (true/false): ");
                    boolean licence = sc.nextBoolean();

                    if (licence) {
                        System.out.print("Vehicle available? (true/false): ");
                        boolean available = sc.nextBoolean();

                        if (available) {
                            double amount = rate * days;
                            double discount = 0;

                            if (days >= 7) {
                                discount = amount * 0.15;
                            } else if (days >= 3) {
                                discount = amount * 0.05;
                            }

                            double total = amount - discount;

                            System.out.println("Rental confirmed for " + name);
                            System.out.println("Rental amount: Rs." + amount);
                            System.out.println("Discount: Rs." + discount);
                            System.out.println("Total: Rs." + total);
                        } else {
                            System.out.println("Vehicle unavailable");
                        }
                    } else {
                        System.out.println("Valid driving licence required");
                    }
                } else {
                    System.out.println("Invalid rental duration");
                }
            } else {
                System.out.println("Invalid vehicle selection");
            }
        } else {
            System.out.println("Customer must be at least 18 years old");
        }

        sc.close();
    }
}