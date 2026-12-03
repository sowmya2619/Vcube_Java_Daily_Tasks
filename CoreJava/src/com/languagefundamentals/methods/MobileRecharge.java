package com.languagefundamentals.methods;

import java.util.Scanner;

public class MobileRecharge {

    void rechargeConfirmation(long mobileNumber, double rechargeAmount,
                              int validityDays) {

        System.out.println("\n----- Recharge Details -----");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Recharge Amount: " + rechargeAmount);
        System.out.println("Validity: " + validityDays + " days");
        System.out.println("Recharge Successful!");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Number: ");
        long mobile = sc.nextLong();

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Validity Days: ");
        int days = sc.nextInt();

        MobileRecharge recharge = new MobileRecharge();

        recharge.rechargeConfirmation(mobile, amount, days);

        sc.close();
    }
}