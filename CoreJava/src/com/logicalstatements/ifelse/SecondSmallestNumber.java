package com.logicalstatements.ifelse;

import java.util.Scanner;

/*
 * Problem statement
You are given five integers: a, b, c, d, and e.

Find the second-smallest distinct number.

If all five numbers are equal, print No second smallest number.
Test cases
Input	Expected output
10, 20, 30, 40, 50	20
50, 10, 20, 10, 30	20
5, 5, 8, 8, 10	8
-10, -20, -5, -15, -30	-20
7, 7, 7, 7, 7	No second smallest number
100, 90, 80, 70, 60	70
Conditions
1. Use only if-else statements.
2. No arrays.
3. No loops.
4. No sorting.
5. No Math.min() or Math.max().
6. Handle duplicate and negative values.*/
public class SecondSmallestNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value a:");
		int a=sc.nextInt();
		System.out.println("Enter value b:");
		int b=sc.nextInt();
		System.out.println("Enter value c:");
		int c=sc.nextInt();
		System.out.println("Enter value d:");
		int d=sc.nextInt();
		System.out.println("Enter value e:");
		int e=sc.nextInt();
		int smallest=0;
		int secsmall=0;
		if(a>b && a>c && a>d && a>e) {
			smallest=a;
		}
		else if(b>a && b>c && b>d && b>e) {
			smallest=b;
		}
		else if(c>a && c>b && c>d && c>e) {
			smallest=c;
		}
		else if(d>a && d>c && d>b && d>e) {
			smallest=d;
		}
		else {
			smallest=e;
		}
		if(a>=smallest) {
			secsmall=a;
		}
		else if(b<=smallest && b>=secsmall) {
			secsmall=b;
		}
		else if(c>smallest && c<secsmall) {
			secsmall=c;
		}
		else if(d>smallest && d<secsmall) {
			secsmall=d;
		}
		else {
			secsmall=e;
		}
		System.out.println("SecondSmallest :"+secsmall);
	}

}
