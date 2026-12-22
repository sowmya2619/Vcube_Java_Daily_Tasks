package com.logicalstatements.ifelse;

import java.util.Scanner;

public class PositiveNegativeOrZero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number to check whethere the number is positive negative or zero:");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("number is positive :"+num);
		}
		else if(num<0) {
			System.out.println("number is negative: "+num);
		}
		else {
			System.out.println("number is zero :"+num);
		}
		
	}

}
