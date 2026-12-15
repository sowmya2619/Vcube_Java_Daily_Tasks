package com.javaoperators;
/*2. Shopping Mall Billing System

A customer purchases:
- 3 shirts at ₹850 each.
- 2 jeans at ₹1,200 each.
- 1 pair of shoes at ₹2,500.
   Apply a discount of ₹500 and calculate the final bill using assignment operators.*/
public class ShoppingMallBillingSystem {

	public static void main(String[] args) {
		int shirts3=850;
		int jeans2=1200;
		int shoes1=2500;
		int total=shirts3+jeans2+shoes1;
		System.out.println("Bill Before Applying Discount 500:"+total);
		total-=500;
		System.out.println("Bill After Applying Discount 500:"+total);
		

	}

}
