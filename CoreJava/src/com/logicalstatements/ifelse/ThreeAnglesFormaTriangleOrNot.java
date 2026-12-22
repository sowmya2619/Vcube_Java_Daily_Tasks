package com.logicalstatements.ifelse;

import java.util.Scanner;

public class ThreeAnglesFormaTriangleOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter angle 1 for triangle");
		int a=sc.nextInt();
		System.out.println("Enter angle 2 for triangle");
		int b=sc.nextInt();
		System.out.println("Enter angle 3 for triangle");
		int c=sc.nextInt();
		int sum=a+b+c;
		if(sum==180) {
			System.out.println(a+","+b+","+c+" three angles used to form a triangle:"+sum);
		}
		else {
			System.out.println(a+","+b+","+c+" three angles not used to form a triangle:"+sum);
		}
	}

}
