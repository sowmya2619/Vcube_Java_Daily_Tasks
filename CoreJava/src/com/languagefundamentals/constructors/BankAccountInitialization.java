package com.languagefundamentals.constructors;

/*
 * 4. Bank Account Initialization

Create a BankAccount class.

Requirements:
- Constructor 1: Default account.
- Constructor 2: Account number and holder name.
- Constructor 3: Account number, holder name and balance.
- Constructor 4: All fields including account type.
- Use this() to avoid repeated initialization.
 */
public class BankAccountInitialization {
	Integer AccountNumber;
	String HolderName;
	Double Balance;
	String AccountType;
	BankAccountInitialization(Integer AccountNumber,String HolderName,Double Balance,String AccountType){
		this.AccountNumber=AccountNumber;
		this.HolderName=HolderName;
		this.Balance=Balance;
		this.AccountType=AccountType;
	}
	BankAccountInitialization(Integer AccountNumber,String HolderName,Double Balance){
		this(AccountNumber,HolderName,Balance,"Savings");
	}
	BankAccountInitialization(Integer AccountNumber,String HolderName){
		this(AccountNumber,HolderName,20000.00);
	}
	BankAccountInitialization(Integer AccountNumber){
		this(AccountNumber,"Anandh");
	}
	BankAccountInitialization(){
		this(129090);
	}
	public static void main(String args[]) {
		BankAccountInitialization o1=new BankAccountInitialization();
		o1.displayBankDetails();
	}
	void displayBankDetails() {
		System.out.println("AccountNumber :"+AccountNumber);
		System.out.println("HolderName :"+HolderName);
		System.out.println("Balance :"+Balance);
		System.out.println("AccountType :"+AccountType);
		
	}
}
