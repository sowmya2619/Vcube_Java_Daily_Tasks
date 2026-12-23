
package com.logicalstatements.ifelse.poc;

/*
 * Step 1: ATM card verification
Ask the customer:
- Does the customer have an active ATM card?
- If yes, proceed to PIN verification.
- Otherwise, display "Your ATM card is inactive."
Step 2: PIN verification
- Ask the customer to enter a four-digit PIN.
- If the PIN is correct, proceed.
- Otherwise, allow up to three attempts.
- After three incorrect attempts, block the card for this simulation.
Step 3: Select banking operation
Display:
1. Balance Enquiry
2. Cash Withdrawal
3. Cash Deposit
4. Mini Statement
5. Fund Transfer


Step 4: Balance enquiry
- Display the current account balance.
- If balance is zero, display "Insufficient balance."
Step 5: Cash withdrawal
Conditions:
- Withdrawal amount must be greater than zero.
- Amount must be a multiple of ₹100.
- Amount must not exceed the available balance.
- Daily withdrawal limit is ₹25,000.
- ATM must have sufficient cash.
If all conditions are satisfied, calculate the remaining balance.
Step 6: Cash deposit
- Deposit amount must be greater than zero.
- Maximum deposit allowed per transaction is ₹50,000.
- If valid, update the account balance.
Step 7: Fund transfer
- Ask for beneficiary account number.
- Ask for transfer amount.
- Check sufficient balance.
- Minimum transfer amount is ₹100.
- Maximum transfer amount is ₹1,00,000.
If all conditions are satisfied, display successful transfer.
Step 8: Mini statement
Display the following sample information:
========== MINI STATEMENT ==========

Account Holder : Sowmya
Account Number : XXXXX1234

Last Transactions:
1. ATM Withdrawal : 2000
2. UPI Payment    : 500
3. Cash Deposit   : 5000

Available Balance: 25000

====================================*/
import java.util.Scanner;

public class ATMcardVerification {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean activeCard = true;
        int correctPin = 1234;
        double balance = 25000;
        double atmCash = 50000;

        //System.out.println("===== WELCOME TO ATM =====");

        System.out.println("Is your ATM card active? (true/false)");
        boolean cardStatus = sc.nextBoolean();

        if (cardStatus == activeCard) {

            System.out.println("Your card is active!");

            System.out.println("Enter your four-digit PIN:");
            int pin = sc.nextInt();

            if (pin == correctPin) {

                System.out.println("PIN verified successfully!");

                System.out.println("\nSelect Banking Operation:");
                System.out.println("1. Balance Enquiry");
                System.out.println("2. Cash Withdrawal");
                System.out.println("3. Cash Deposit");
                System.out.println("4. Mini Statement");
                System.out.println("5. Fund Transfer");

                int choice = sc.nextInt();

                if (choice == 1) {

                    if (balance > 0) {
                        System.out.println("Available Balance: " + balance);
                    } else {
                        System.out.println("Insufficient balance!");
                    }

                } else if (choice == 2) {

                    System.out.println("Enter withdrawal amount:");
                    double amount = sc.nextDouble();

                    if (amount > 0) {

                        if (amount % 100 == 0) {

                            if (amount <= balance) {

                                if (amount <= 25000) {

                                    if (amount <= atmCash) {

                                        balance = balance - amount;

                                        atmCash = atmCash - amount;

                                        System.out.println("Withdrawal successful!");
                                        System.out.println("Withdrawn Amount: " + amount);
                                        System.out.println("Remaining Balance: " + balance);

                                    } else {
                                        System.out.println("ATM has insufficient cash!");
                                    }

                                } else {
                                    System.out.println("Daily withdrawal limit is ₹25,000!");
                                }

                            } else {
                                System.out.println("Insufficient account balance!");
                            }

                        } else {
                            System.out.println("Amount must be a multiple of ₹100!");
                        }

                    } else {
                        System.out.println("Enter a valid withdrawal amount!");
                    }

                } else if (choice == 3) {

                    System.out.println("Enter deposit amount:");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {

                        if (deposit <= 50000) {

                            balance = balance + deposit;

                            System.out.println("Cash deposited successfully!");
                            System.out.println("Deposited Amount: " + deposit);
                            System.out.println("Updated Balance: " + balance);

                        } else {
                            System.out.println("Maximum deposit limit is ₹50,000!");
                        }

                    } else {
                        System.out.println("Enter a valid deposit amount!");
                    }

                } else if (choice == 4) {

                    System.out.println("\n========== MINI STATEMENT ==========");

                    System.out.println("Account Holder : Sowmya");
                    System.out.println("Account Number : XXXXX1234");

                    System.out.println("\nLast Transactions:");

                    System.out.println("1. ATM Withdrawal : 2000");
                    System.out.println("2. UPI Payment    : 500");
                    System.out.println("3. Cash Deposit   : 5000");

                    System.out.println("\nAvailable Balance: " + balance);

                    System.out.println("====================================");

                } else if (choice == 5) {

                    System.out.println("Enter beneficiary account number:");
                    String accountNumber = sc.next();

                    if (accountNumber.length() == 12) {

                        System.out.println("Enter transfer amount:");
                        double transferAmount = sc.nextDouble();

                        if (transferAmount >= 100) {

                            if (transferAmount <= 100000) {

                                if (transferAmount <= balance) {

                                    balance = balance - transferAmount;

                                    System.out.println("Fund transfer successful!");
                                    System.out.println("Beneficiary Account: " + accountNumber);
                                    System.out.println("Transferred Amount: " + transferAmount);
                                    System.out.println("Remaining Balance: " + balance);

                                } else {
                                    System.out.println("Insufficient account balance!");
                                }

                            } else {
                                System.out.println("Maximum transfer limit is ₹1,00,000!");
                            }

                        } else {
                            System.out.println("Minimum transfer amount is ₹100!");
                        }

                    } else {
                        System.out.println("Invalid beneficiary account number!");
                    }

                } else {
                    System.out.println("Invalid banking operation!");
                }

            } else {

                System.out.println("Incorrect PIN! Attempt 1 of 3.");

                System.out.println("Enter PIN again:");
                pin = sc.nextInt();

                if (pin == correctPin) {

                    System.out.println("PIN verified successfully!");

                    System.out.println("You can now access banking services.");

                } else {

                    System.out.println("Incorrect PIN! Attempt 2 of 3.");

                    System.out.println("Enter PIN again:");
                    pin = sc.nextInt();

                    if (pin == correctPin) {

                        System.out.println("PIN verified successfully!");

                        System.out.println("You can now access banking services.");

                    } else {

                        System.out.println("Incorrect PIN! Attempt 3 of 3.");

                        System.out.println("Your ATM card has been blocked!");

                    }
                }
            }

        } else {

            System.out.println("Your ATM card is inactive!");

        }

        sc.close();
    }
}
