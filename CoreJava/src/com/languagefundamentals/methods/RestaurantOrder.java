package com.languagefundamentals.methods;

import java.util.Scanner;

public class RestaurantOrder {

    void calculateBill(String foodName, int quantity,
                       double pricePerItem) {

        double totalBill = quantity * pricePerItem;

        System.out.println("\n----- Restaurant Bill -----");
        System.out.println("Food Name: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price Per Item: " + pricePerItem);
        System.out.println("Total Bill: " + totalBill);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Food Name: ");
        String food = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price Per Item: ");
        double price = sc.nextDouble();

        RestaurantOrder order = new RestaurantOrder();

        order.calculateBill(food, quantity, price);

        sc.close();
    }
}