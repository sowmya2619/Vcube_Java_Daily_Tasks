package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Consumer name: ");
        String name = sc.nextLine();

        System.out.print("Consumer number: ");
        int consumerNo = sc.nextInt();

        System.out.print("Is connection active? (true/false): ");
        boolean active = sc.nextBoolean();

        if (consumerNo > 0 && active) {
            System.out.print("Units consumed: ");
            int units = sc.nextInt();

            if (units >= 0) {
                double bill = 0;

                if (units <= 100) {
                    bill = units * 2;
                } else if (units <= 200) {
                    bill = (100 * 2) + (units - 100) * 3;
                } else if (units <= 300) {
                    bill = (100 * 2) + (100 * 3)
                            + (units - 200) * 5;
                } else {
                    bill = (100 * 2) + (100 * 3)
                            + (100 * 5) + (units - 300) * 7;
                }

                double surcharge = 0;

                if (units > 500) {
                    surcharge = bill * 0.10;
                }

                double total = bill + surcharge;

                System.out.println("\n--- ELECTRICITY BILL ---");
                System.out.println("Consumer: " + name);
                System.out.println("Consumer number: " + consumerNo);
                System.out.println("Units: " + units);
                System.out.println("Energy charges: Rs." + bill);
                System.out.println("Surcharge: Rs." + surcharge);
                System.out.println("Total bill: Rs." + total);
            } else {
                System.out.println("Invalid units");
            }
        } else {
            System.out.println("Invalid consumer number or inactive connection");
        }

        sc.close();
    }
}
