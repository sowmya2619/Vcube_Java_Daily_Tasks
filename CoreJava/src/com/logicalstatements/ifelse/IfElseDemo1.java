package com.logicalstatements.ifelse;

import java.util.Scanner;

public class IfElseDemo1 {

	public static void main(String[] args) {

			Scanner sc=new Scanner(System.in);
			int age=sc.nextInt();
			if(age>18) {
				System.out.println("Eligible for Vote");
			}
			System.out.println("Not Eligible");

		}

}
