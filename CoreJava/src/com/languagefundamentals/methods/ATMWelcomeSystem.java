package com.languagefundamentals.methods;

public class ATMWelcomeSystem {

    static void welcomeMessage() {
        System.out.println("Welcome to SBI ATM.");
    }

    static void insertCardMessage() {
        System.out.println("Please insert your card.");
    }

    static void pinMessage() {
        System.out.println("Enter your PIN.");
    }

    static void thankYouMessage() {
        System.out.println("Thank you for banking with us.");
    }

    public static void main(String[] args) {

        welcomeMessage();
        insertCardMessage();
        pinMessage();
        thankYouMessage();

    }
}