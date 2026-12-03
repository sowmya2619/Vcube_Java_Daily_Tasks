package com.vcubelabtask;

public class BankAccountAutoNumber {

    static long nextAccountNumber = 1001;

    long accountNumber;
    String holderName;
    String mobileNumber;
    String ifscCode;
    double balance;

    void setDetails(String holderName, String mobileNumber,
                    String ifscCode, double balance) {

        accountNumber = nextAccountNumber++;

        this.holderName = holderName;
        this.mobileNumber = mobileNumber;
        this.ifscCode = ifscCode;
        this.balance = balance;
    }

    void printDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("IFSC Code: " + ifscCode);
        System.out.println("Balance: " + balance);

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        BankAccountAutoNumber b1 = new BankAccountAutoNumber();
        BankAccountAutoNumber b2 = new BankAccountAutoNumber();

        b1.setDetails("Sowmya", "9000000001", "BANK0001001", 25000);
        b2.setDetails("Ravi", "9000000002", "BANK0001002", 35000);

        b1.printDetails();
        b2.printDetails();
    }
}