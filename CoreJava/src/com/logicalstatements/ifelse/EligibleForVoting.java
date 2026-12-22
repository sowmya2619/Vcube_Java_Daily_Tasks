package com.logicalstatements.ifelse;

import java.util.Scanner;

public class EligibleForVoting {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age to check u are eligible for voting or not:");
		int age=sc.nextInt();
		if(age>18) {
			System.out.println("you are eligible for voting :"+age);
		}
		else
			System.out.println("you are not eligible for voting :"+age);

	}

}
