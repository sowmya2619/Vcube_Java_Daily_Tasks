package com.vcubelabtask;

import java.util.Scanner;

/*Write a Java program to check whether a given number is even or odd using the bitwise operator.*/
public class EvenorOddUsingBitwiseOp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter value of a:");
		int a=sc.nextInt();
		int b=a&2;
		if(b%2==0) {
		System.out.println("even :"+a);
		}
		else {
			System.out.println("odd :" +a);
		}
		//if(a&1==1)?odd:even;
	}

}
