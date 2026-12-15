package com.languagefundamentals.constructors;

import java.math.BigInteger;

/*Bank Account Creation
Create a BankAccount class with:
- Account Number
- Account Holder Name
- Balance
Requirements:
- If an account is created without passing values, initialize the balance to 
₹1,000 using a no-argument constructor.
- If values are passed, initialize the account with the given details.
- Display account information.*/
public class BankAccount {
	long AccountNumber;
	String AccountHolderName;
	double Balance=1000;
	BankAccount(){
		Balance=1000;
	}
	BankAccount(long AccountNumber,String AccountHolderName){
		this.AccountNumber=AccountNumber;
		this.AccountHolderName=AccountHolderName;
	}
	public static void main(String[] args) {
		BankAccount ob=new BankAccount();
		ob.displayDetails();
		BankAccount ob1=new BankAccount(7780381794L,"Ram");
		ob1.displayDetails();

	}
	void displayDetails() {
		System.out.println("AccountNumber :"+AccountNumber);
		System.out.println("AccountHolderName :"+AccountHolderName);
		System.out.println("AccountBalance :"+Balance);
	}

}
