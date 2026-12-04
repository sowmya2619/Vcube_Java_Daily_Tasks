package com.languagefundamentals.methods;
/*14. Restaurant Bill Splitter

Four friends visit a restaurant.

Create a method that accepts the total bill and number of friends.

Calculate how much each friend should pay.*/

import java.util.Scanner;

public class BillSplitter {
	static BillSplitter order = new BillSplitter();
	double totalBill=0;
	int noofFriends;

	public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Food Name: ");
	        String food = sc.nextLine();

	        System.out.print("Enter Quantity: ");
	        int quantity = sc.nextInt();

	        System.out.print("Enter Price Per Item: ");
	        double price = sc.nextDouble();
	        
	        System.out.println("Enter no of friends went to restaurant:");
	        order.noofFriends=sc.nextInt();

	        

	        order.calculateBill(food, quantity, price);
	        System.out.println("each one should pay:"+order.friendsToPay());
	        
	        

	        sc.close();
	
	}

    void calculateBill(String foodName, int quantity,
                       double pricePerItem) {

        order.totalBill = quantity * pricePerItem;

        System.out.println("\n----- Restaurant Bill -----");
        System.out.println("Food Name: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price Per Item: " + pricePerItem);
        System.out.println("Total Bill: " + totalBill);

    }
    double friendsToPay() {
    		return this.totalBill/this.noofFriends;
    }



}
