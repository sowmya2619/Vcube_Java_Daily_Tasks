package com.javaoperators;

/*3. ATM Withdrawal System

An account has ₹50,000. Perform these transactions sequentially:
- Deposit ₹5,000.
- Withdraw ₹8,000.
- Withdraw ₹12,500.
- Deposit ₹3,500.
   Display the final balance.*/
public class ATMWithdrawlSystem {
	static int accountMoney=50000;
	public static void main(String[] args) {
		ATMWithdrawlSystem o1=new ATMWithdrawlSystem();
		System.out.println("Amount deposited 5000, then final amount :"+o1.deposit(5000));
		System.out.println("Amount withdraw 8000, then final amount :"+o1.withdraw(8000));
		System.out.println("Amount withdraw 12500, then final amount :"+o1.withdraw(12500));
		System.out.println("Amount deposited 3500, then final amount :"+o1.deposit(3500));
		System.out.println("final balance amount :"+o1.display());
		
	}
	double deposit(int damount) {
		return this.accountMoney+=damount;
	}
	double withdraw(int wamount) {
		return this.accountMoney-=wamount;
	}
	double display() {
		return this.accountMoney;
	}
}
