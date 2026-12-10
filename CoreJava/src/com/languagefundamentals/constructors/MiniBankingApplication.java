package com.languagefundamentals.constructors;

/*30. Mini Banking Application – Final Challenge

Create a Bank class and an Account class.

Requirements:
- Bank name
- Account number
- Account holder name
- Initial balance
- Account type
Rules:
- Create multiple accounts.
- Use different constructors to initialize account details.
- Allow deposits and withdrawals.
- Prevent withdrawals when the balance is insufficient.
- Find the richest account holder.
- Calculate total bank deposits.*/
class Account{
	String BankName;
	Long AccountNumber;
	String AccountHolderName;
	Integer InitialBalance;
	String AccountType;
	Integer Amount;
	Account(String BankName,Long AccountNumber){
		this.BankName=BankName;
		this.AccountNumber=AccountNumber;
	}
	Account(String BankName){
		this(BankName,1245678L);
	}
	Account(){
		//this();//Recursive constructor invocation Account()
		this("unknown");
	}
}

public class MiniBankingApplication extends Account {
	/*String BankName;
	Long AccountNumber;
	String AccountHolderName;
	Integer InitialBalance;
	String AccountType;*/
	MiniBankingApplication(){
		super();
	}
	public static void main(String[] args) {
		MiniBankingApplication o1=new MiniBankingApplication();
		o1.display();
		
	}
	void Withdraw() {
		if(InitialBalance<=Amount) {
			InitialBalance=InitialBalance-Amount;
		}
		else {
			System.out.println("Insuffient balance to withdraw");
		}
	}
	void display() {
		System.out.println(BankName);
		System.out.println(AccountNumber);
		System.out.println(AccountHolderName);
		System.out.println(InitialBalance);
		System.out.println(AccountType);
	}
	

}
