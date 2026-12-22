package com.vcubelabtask;

import java.util.Scanner;

/*Take a person's age as input. Print if they are eligible to vote (18+). 
 * If they are 60 or older, also print that they qualify for senior citizen benefits.*/
public class EligibleForVoting {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if(age>18 && age<60) {
			System.out.println("Eligible to voting");
		}
		else if(age>=60) {
			System.out.println("Eligiblle for Voting and Qualify for senior citizen benifits");
		}
		else {
			System.out.println("");
		}
		
	}

}
