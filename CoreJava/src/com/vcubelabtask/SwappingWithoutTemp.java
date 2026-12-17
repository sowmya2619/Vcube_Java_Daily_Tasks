package com.vcubelabtask;

import java.util.Scanner;

/*Write a Java program to swap two numbers without using a temporary variable. 
 * Read two numbers from the user and display the values before and after swapping.*/
public class SwappingWithoutTemp {

	public static void main(String[] args) {
		int a;
		int b;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value a:");
		a=sc.nextInt();
		System.out.println("Enter Value b:");
		b=sc.nextInt();
		System.out.println("Value of a before Swapping:"+a);
		System.out.println("Value of b before Swapping:"+b);
		a+=b;
		System.out.println(a);
		b=a-b;
		System.out.println(b);
		a-=b;
		System.out.println(a);
		//a=10,b=20//10+20=a==>30//b-a==>20-30=10
		System.out.println("A value after swapping:"+a);
		System.out.println("B value after swapping:"+b);
		

	}

}
