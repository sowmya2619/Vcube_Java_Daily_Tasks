package com.languagefundamentals.constructors;

import java.util.Scanner;

/*11. ATM Account Initialization

Create an ATM class with:
- Account Holder
- PIN
- Available Balance
Requirements:
- Initialize an account with default values.
- Initialize another account with user-provided details.
- Check whether the withdrawal amount is within the available balance.
- Display the remaining balance.*/
public class ATMAccount {
	static ATMAccount o1=new ATMAccount();
	String HolderName;
	Integer PIN;
	Integer AvailableBalance;
	int amount;
	ATMAccount(){
		HolderName="Ram";
		PIN=2619;
		AvailableBalance=10000;
	}
	ATMAccount(String HolderName,Integer PIN,Integer AvailableBalance){
		this.HolderName=HolderName;
		this.PIN=PIN;
		this.AvailableBalance=AvailableBalance;
	}
	public static void main(String[] args) {
		
		o1.withDraw();
		

	}
	void withDraw() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter amount to withdraw");
		o1.amount=sc.nextInt();
		
		if(o1.amount>=AvailableBalance) {
			AvailableBalance=AvailableBalance-o1.amount;
		}
		else {
			System.out.println("Insufficient balance to withdraw");
		}
		ATMAccount o3=new ATMAccount();
		o3.display();
		ATMAccount o2=new ATMAccount("akon",1915,1000000);
		o2.display();
	}
	void display() {
		System.out.println(HolderName);
		System.out.println(PIN);
		System.out.println(AvailableBalance);
	}
}
