package com.logicalstatements.ifelse;

import java.util.Scanner;

public class DivisibleBy5And11 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check whether the number is divisible by 5 and 11");
		int n=sc.nextInt();
		if(n%5==0 &&n%11==0) {
			System.out.println(+n+" is divisible by 5 and 11");
		}
		else {
			System.out.println(+n+" is not divisible by 5 and 11");
		}

	}

}
