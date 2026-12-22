package com.vcubelabtask;

import java.util.Scanner;

/*Given an integer, print "Even" if it is divisible by 2 else print "odd"*/
public class EvenOrOddUsingMod {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check whether the number is even or odd:");
		int n=sc.nextInt();
		if(n%2==0 &&(n & 1)==0) {
			System.out.println("Entered number is divisible by 2 so number is even:"+n);
		}
		else {
			System.out.println("Entered number is  not divisible by 2 so number is odd:"+n);
		}

	}

}
