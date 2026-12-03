package com.vcubelabtask;

public class BillingSystem {

    public static void main(String[] args) {

        byte itemCount = 5;
        double itemPrice = 12.50;
        int discount = 10;
        char grade = 'A';

        // Widening casting
        double exactDiscount = discount;

        double subtotal = itemCount * itemPrice;

        double finalBill =
                subtotal - (subtotal * exactDiscount / 100);

        // Narrowing casting
        int roundedBill = (int) finalBill;

        int gradeCode = grade;

        System.out.println("Final Bill: " + finalBill);
        System.out.println("Rounded Bill: " + roundedBill);
        System.out.println("Grade Code: " + gradeCode);
    }
}