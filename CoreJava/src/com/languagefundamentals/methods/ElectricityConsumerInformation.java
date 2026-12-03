package com.languagefundamentals.methods;

import java.util.Scanner;

public class ElectricityConsumerInformation {

    void displayConsumerDetails(int consumerNumber, String customerName,
                                long meterNumber) {

        System.out.println("\n----- Electricity Consumer Details -----");
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Meter Number: " + meterNumber);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Consumer Number: ");
        int consumer = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Meter Number: ");
        long meter = sc.nextLong();

        ElectricityConsumerInformation consumerInfo =
                new ElectricityConsumerInformation();

        consumerInfo.displayConsumerDetails(consumer, name, meter);

        sc.close();
    }
}