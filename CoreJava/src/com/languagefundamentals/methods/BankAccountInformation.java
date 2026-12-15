package com.languagefundamentals.methods;

import java.util.Scanner;

public class BankAccountInformation {

    void accountInfo(String accountHolder, long accountNumber,
                     String bankName, String accountType, String branch) {

        System.out.println("\n----- Bank Account Information -----");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Branch: " + branch);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long number = sc.nextLong();

        sc.nextLine();

        System.out.print("Enter Bank Name: ");
        String bank = sc.nextLine();

        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        BankAccountInformation account = new BankAccountInformation();

        account.accountInfo(name, number, bank, type, branch);

        sc.close();
    }
}