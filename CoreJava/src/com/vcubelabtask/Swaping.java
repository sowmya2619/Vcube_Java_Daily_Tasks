package com.vcubelabtask;

import java.util.Scanner;

/*Write a Java program to swap two numbers using a temporary variable.
 *Read two numbers from the user and display the values before and after swapping.*/
public class Swaping {
	int temp;
	int a,b;
	public static void main(String[] args) {
		int temp;
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter value a:");
		a=sc.nextInt();
		System.out.print("Enter Value b:");
		b=sc.nextInt();
		System.out.println("A value before swapping:"+a);
		System.out.println("B value before swapping:"+b);
		System.out.println("Swapping of two numbers");
		temp=a;
		a=b;
		b=temp;
		System.out.println("A Value after swapping:"+a);
		System.out.println("B value after swapping:"+b);
	}

}
