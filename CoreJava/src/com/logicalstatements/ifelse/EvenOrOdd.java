package com.logicalstatements.ifelse;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number to check whether a number is even or odd: ");
		int num=sc.nextInt();
		if((num & 1)==0 && num%2==0 ) {
			System.out.println("even number: "+num);
		}
		else
		System.out.println("odd number: "+num);
	}

}
