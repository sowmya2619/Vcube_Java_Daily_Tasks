package com.logicalstatements.ifelse;

import java.util.Scanner;

public class IfElseDemo2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter age to check eligiblle for voting or not :");
		int age=sc.nextInt();
		if(age>18) 
			System.out.println("eligible for voting");
			System.out.println("congratulations");
			//if condition is true both statements are executed if the condition is false 
			//the second statement is executed because
			//if block contains only one statement when the curly braces are not specified
		

	}

}
