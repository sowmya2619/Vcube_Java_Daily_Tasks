package com.logicalstatements.switchcase;

import java.util.Scanner;

public class ATMApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        String lastTransaction = "No transactions yet";
        boolean con=false;
        do {
        System.out.println("Welcome to ATM");

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Mini Statement");
        System.out.println("5. Exit");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Balance: Rs." + balance);
                break;

            case 2:
                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();

                if (deposit > 0) {
                    balance += deposit;
                    lastTransaction = "Deposited Rs." + deposit;

                    System.out.println("Deposit Successful");
                    System.out.println("Balance: Rs." + balance);
                } else {
                    System.out.println("Invalid Deposit Amount");
                }
                break;

            case 3:
                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();

                if (withdraw <= 0) {
                    System.out.println("Invalid Amount");
                } else if (withdraw > balance) {
                    System.out.println("Insufficient Balance");
                } else {
                    balance -= withdraw;
                    lastTransaction = "Withdrawn Rs." + withdraw;

                    System.out.println("Withdrawal Successful");
                    System.out.println("Balance: Rs." + balance);
                }
                break;

            case 4:
                System.out.println("Mini Statement");
                System.out.println(lastTransaction);
                System.out.println("Available Balance: Rs." + balance);
                break;

            case 5:
                System.out.println("Thank you for using ATM");
                break;

            default:
                System.out.println("Invalid Choice");
           
        }
        System.out.println("do u want to continue if yes enter true if no false");
        con=sc.nextBoolean();
        }while(con==true);
        sc.close();
    }
}
