package com.vcubelabtask;

public class PencilPurchase {

    public static void main(String[] args) {

        int priceOfPencil = 7;

        int amount = 100;

        int pencils = amount / priceOfPencil;

        int remainingBalance = amount % priceOfPencil;

        System.out.println("Price of Pencil: " + priceOfPencil);

        System.out.println("Available Amount: " + amount);

        System.out.println("Number of Pencils: " + pencils);

        System.out.println("Remaining Balance: " + remainingBalance);
    }
}