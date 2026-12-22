package com.logicalstatements.ifelse;

import java.util.Scanner;

/*ATM withdrawal: check balance and minimum balance requirements.*/
public class ATMWitdraw {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter minimum balance of your account:");
		int minBalance=sc.nextInt();
		System.out.println("enter amount to withdraw or deposit:");
		int amount=sc.nextInt();
		int balance=0;
		balance+=minBalance;
		
		if(minBalance<1000) {
			System.out.println("No sufficient balance to withdraw please deposit:");
		}
		else {
			balance-=amount;
			System.out.println("final Amount after withdraw: "+balance);
		}
	}
//	void withdraw(int amount) {
//		if()
//	}
}
