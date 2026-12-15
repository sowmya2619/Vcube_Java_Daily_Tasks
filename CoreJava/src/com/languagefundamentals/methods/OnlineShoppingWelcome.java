package com.languagefundamentals.methods;

import java.util.Scanner;

public class OnlineShoppingWelcome {

    void shoppingWelcome(String customerName, String productName) {

        System.out.println("\n----- Shopping Welcome -----");
        System.out.println("Welcome, " + customerName + "!");
        System.out.println("You selected: " + productName);
        System.out.println("Happy Shopping!");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String customer = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();

        OnlineShoppingWelcome shopping = new OnlineShoppingWelcome();

        shopping.shoppingWelcome(customer, product);

        sc.close();
    }
}