package com.logicalstatements.ifelse;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter units to check amount:");
		int units=sc.nextInt();
		int amount=100;
		if(units<=100) {
			amount*=2;
			System.out.println("amount for "+units+" current :"+amount);
		}
		else if(units>100 && units<=200) {
			amount*=3;
			System.out.println("amount for "+units+" current :"+amount);
		}
		else if(units>200 && units<=300){
			amount*=5;
			System.out.println("amount for "+units+" current :"+amount);
		}
		else {
			amount*=7;
			System.out.println("amount for "+units+" current :"+amount);
		}

	}

}
