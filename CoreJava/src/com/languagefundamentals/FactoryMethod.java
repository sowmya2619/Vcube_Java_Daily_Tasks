package com.languagefundamentals;

import java.util.Scanner;

/*DTO-Data Transfer Object a simple, 
 logic-free object used to carry data between 
 different layers of an application 
 (such as between a Controller and a Service) 
 or across REST API calls*/
class Restaurant{
	int restaurantID;
	String restaurantName;
	String restaurantAdd;
	long restaurantContact;
}

public class FactoryMethod {
	static Scanner sc=new Scanner(System.in);
	//factory method 
	static Restaurant setRestaurantDetails() {
		Restaurant r=new Restaurant();
		System.out.println("Enter Restaurant Details:");
		System.out.println("Enter RestaurantID :");
		r.restaurantID=sc.nextInt();
		System.out.println("Enter RestaurantName :");
		sc.nextLine();
		r.restaurantName=sc.nextLine();
		System.out.println("Enter RestaurantAdd :");
		r.restaurantAdd=sc.nextLine();
		System.out.println("Enter RestaurantContact :");
		r.restaurantContact=sc.nextLong();
		return r;
		
	}

	public static void main(String[] args) {
		Restaurant r1=setRestaurantDetails();
		System.out.println("Restaurant Id :"+r1.restaurantID);
		System.out.println("Restaurant Name :"+r1.restaurantName);
		System.out.println("Restaurant Address :"+r1.restaurantAdd);
		System.out.println("Restaurant Contact :"+r1.restaurantContact);
	}

}
