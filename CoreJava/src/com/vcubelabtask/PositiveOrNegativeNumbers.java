package com.vcubelabtask;

import java.util.Scanner;

/*Take an integer input and print "Positive" if the number is greater than zero. 
 * if the number is less than zero print "negative".*/
public class PositiveOrNegativeNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check number is positive or negative");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("Positive Number: "+num);
		}
		else {
			System.out.println("Negative Number: "+num);
		}
		

	}

}
