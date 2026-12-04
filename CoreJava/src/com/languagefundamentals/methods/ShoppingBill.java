package com.languagefundamentals.methods;

import java.util.Scanner;

/*11. Shopping Bill Calculator

A customer purchases three products.

Create a method that accepts three product prices and calculates the total bill.*/
public class ShoppingBill {
	static ShoppingBill sb=new ShoppingBill();
	int ProductPrice;
	int TotaBill=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter product Price:");
		int ProductPrice=sc.nextInt();
		System.out.println("Total Bill: "+sb.set_Product_Bill(ProductPrice));

	}
	 int set_Product_Bill(int ProductPrice){
		 sb.TotaBill=sb.TotaBill+(ProductPrice*3);
		 return sb.TotaBill;
		
	}

}
