package com.languagefundamentals.methods;

import java.util.Scanner;

/*15. Mobile Data Calculator

A customer purchases 2.5 GB of data per day for 7 days.

Create a method that accepts daily data and 

number of days and calculates the total data.*/

public class MobileDataCal {
	static Scanner sc=new Scanner(System.in);
	static MobileDataCal mdc=new MobileDataCal(); 
	float data;
	int days;
	double totalData;
	public static void main(String[] args) {
		System.out.println("Enter data Quantity per day: ");
		float data=sc.nextFloat();
		System.out.println("Enter no of days : ");
		int days=sc.nextInt();
		mdc.setDataandDays(data, days);
		System.out.println("Total Data used in"+mdc.days+" days :"+mdc.getTotalData()+" GB");
	}
	void setDataandDays(float data,int days) {
		this.data=data;
		this.days=days;
	}
	double getTotalData() {
		totalData=this.data*this.days;
		return totalData;
	}

}
