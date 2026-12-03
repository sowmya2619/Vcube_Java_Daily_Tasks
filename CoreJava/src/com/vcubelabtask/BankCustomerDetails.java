package com.vcubelabtask;

public class BankCustomerDetails {

    long accountNumber;
    String holderName;
    String mobileNumber;
    double balance;
    String branch;

    void setDetails(long accountNumber, String holderName,
                    String mobileNumber, double balance,
                    String branch) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.mobileNumber = mobileNumber;
        this.balance = balance;
        this.branch = branch;
    }

    void printDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Branch: " + branch);

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        BankCustomerDetails c1 = new BankCustomerDetails();
        BankCustomerDetails c2 = new BankCustomerDetails();
        BankCustomerDetails c3 = new BankCustomerDetails();
        BankCustomerDetails c4 = new BankCustomerDetails();

        c1.setDetails(1001, "Sowmya", "9000000001", 25000, "Machilipatnam");
        c2.setDetails(1002, "Ravi", "9000000002", 30000, "Vijayawada");
        c3.setDetails(1003, "Kiran", "9000000003", 40000, "Hyderabad");
        c4.setDetails(1004, "Priya", "9000000004", 50000, "Bangalore");

        c1.printDetails();
        c2.printDetails();
        c3.printDetails();
        c4.printDetails();
    }
}