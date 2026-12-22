package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Problem: Classify a three-digit number
Given an integer n, determine which category it belongs to.

Your program must follow these rules:
1. If the number is not a three-digit number, print Invalid Number.
2. If it is a palindrome, print Palindrome.
3. If it is not a palindrome but its digits are in strictly increasing order, print Increasing.
4. If its digits are in strictly decreasing order, print Decreasing.
5. Otherwise, print Neither.
Examples
Input	Output
121	Palindrome
123	Increasing
321	Decreasing
456	Increasing
987	Decreasing
112	Neither
100	Neither
999	Palindrome
99	Invalid Number
-123	Invalid Number
Constraints
- Use Java if-else.
- Do not use loops.
- Do not use arrays or strings.
- Do not use built-in sorting or palindrome methods.
- Extract digits using arithmetic operators (/ and %).*/
public class ThreeDigitNumber {
	static int count=0;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a 3-digit number:");
		int n=sc.nextInt();
		if(count>=0) {
			//System.out.println(count);
			if(n<0) {
				System.out.println("Invalid negative number");
			}
			else {
			int n1=n%10;//123 n1=3
			count++;
			int n2=n/10;//123 n2=12
			int n3=n2/10;
			n2=n2%10;
			count++;
			n3=n3%10;
			if(n3==0) {
			count--;
			}
			count++;
			System.out.println("n1 : "+n1);
			System.out.println("n2 : "+n2);
			System.out.println("n3 : "+n3);
			System.out.println(count);
			if(count==3) {
				System.out.println("valid");
			}
			else {
				System.out.println("Invalid number");
			}
			String temp=""+n1+n2+n3;
			//System.out.println(temp);
			int resultInt = Integer.parseInt(temp);
			if(n==resultInt) {
				System.out.println("Palindrome");
			}
			else {
				System.out.println("not Palindrome");
			}
			if(n3>n2 && n3>n1 && n2>n1 && n2<n3) {
					System.out.println("increasing order");
			}
			
			else if(n3>=n2 && n3<=n1 && n2<=n1 && n2<=n3) {
				System.out.println("Neither");
			}
			else {
				System.out.println("decreasing order");
			}
			
		}
			
		}		
	}

}
