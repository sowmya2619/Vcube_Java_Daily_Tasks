package com.vcubelabtask;

/*
1. Write a Java Program to complete the below requirements:

a) Declare an integer literal representing the price of a mobile phone as "15000".

b) Declare a long literal representing a bank balance as "5000000000L".

c) Declare a float literal representing the GST percentage as "18.5F".

d) Declare a double literal representing the discount percentage as "12.5".

e) Calculate the GST amount and discount amount on the mobile phone price.

f) Calculate and display the final price after applying the discount and adding GST.

g) Display all the literal values and the final payable amount.*/


public class GSTandDiscounOfMobile {
	 static GSTandDiscounOfMobile l=new GSTandDiscounOfMobile();
	 double mobilePrice=15000;
	 long bankBal=5000000000L;
    	float GSTPer=18.5F;
	double discountPer=12.5F;
	double finalPrice;

	public static void main(String[] args) {
		System.out.println("Price of the Mobile after adding GST :"+l.calGST());
		System.out.println("Price of the Mobile after adding DISCOUNT :"+l.calDiscount());
		System.out.println("Price of the Mobile after adding GST and removing the :"+l.totalMobilePrice());
	}
	double calGST() {//returning the mobile price after adding GST
		double GST=l.mobilePrice*l.GSTPer/100;
		return GST;
	}
	double calDiscount() {//returns the mobile price after removing Discount
		double Discount=l.mobilePrice*l.discountPer/100;
		return Discount;
		
	}
	double totalMobilePrice() {
		l.finalPrice=(l.mobilePrice+l.calGST())-l.calDiscount();
		return l.finalPrice;
	}

}
