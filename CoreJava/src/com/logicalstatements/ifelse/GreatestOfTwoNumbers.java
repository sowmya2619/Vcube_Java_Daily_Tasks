package com.logicalstatements.ifelse;

import java.util.Scanner;

public class GreatestOfTwoNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of a: ");
		int a=sc.nextInt();
		System.out.println("Enter value of b: ");
		int b=sc.nextInt();
		if(a>b) {
			System.out.println("value of a:"+a+" is bigger than b :"+b);
		}
		else {
			System.out.println("value of b: "+b+" is bigger than a :"+a);
		}

	}

}
