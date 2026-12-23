package com.vcubelabtask;

import java.util.Scanner;

/*Check if a given year is a leap year using nested conditions:
 * • Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.*/
public class LeapYear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int year=sc.nextInt();
		if(year%4==0) {
			if(year%100==0) {
				if(year%400==0) {
					System.out.println("LeapYear");
				}
				else {
					System.out.println("not Leap year");
				}
			}
			else {
				System.out.println("Leap Year");
			}
		}
		else {
			System.out.println("not a leap year");
		}

	}

}
