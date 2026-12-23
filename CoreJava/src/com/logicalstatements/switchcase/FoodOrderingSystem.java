package com.logicalstatements.switchcase;

import java.util.Scanner;

public class FoodOrderingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalBill = 0;
        int choice;

        do {

            System.out.println("\n--- FOOD MENU ---");
            System.out.println("1. Pizza - Rs.250");
            System.out.println("2. Burger - Rs.120");
            System.out.println("3. Biryani - Rs.180");
            System.out.println("4. Fried Rice - Rs.150");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {
                    System.out.println("Invalid Quantity");
                    continue;
                }

                double price = 0;
                String item = "";

                switch (choice) {

                    case 1:
                        item = "Pizza";
                        price = 250;
                        break;

                    case 2:
                        item = "Burger";
                        price = 120;
                        break;

                    case 3:
                        item = "Biryani";
                        price = 180;
                        break;

                    case 4:
                        item = "Fried Rice";
                        price = 150;
                        break;
                }

                double itemTotal = price * quantity;
                totalBill += itemTotal;

                System.out.println("Item: " + item);
                System.out.println("Quantity: " + quantity);
                System.out.println("Item Total: Rs." + itemTotal);

            } else if (choice == 5) {

                System.out.println("Order Completed");

            } else {

                System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        System.out.println("Final Bill: Rs." + totalBill);

        sc.close();
    }
}
