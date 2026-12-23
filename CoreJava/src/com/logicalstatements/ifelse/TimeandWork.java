package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Problem statement
A can complete a particular work in A days, and B can complete the same work in B days.

Given the number of days taken by A and B, determine how long they will take together.

Use the following conditions:
1. If A or B takes zero or fewer days, print Invalid Input.
2. If both take the same number of days, print Both have equal efficiency.
3. If A takes fewer days, print A is more efficient.
4. If B takes fewer days, print B is more efficient.
5. Calculate the number of days required to complete the work together.*/
public class TimeandWork {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value a: ");
		int a=sc.nextInt();
		System.out.println("Enter value b: ");
		int b=sc.nextInt();
		double res=(a*b)/(a+b);
		if(a<0 && b<0) {
			System.out.println("Invalid Input");
		}
		else if(a==b && b==a) {
			System.out.println("Both have equal efficiency");
		}
		else if(a<b) {
			System.out.println("a is more efficient");
		}
		else if(b<a) {
			System.out.println("b is more efficient");
		}
		System.out.println("Together completed work :"+res);		
	}

}
