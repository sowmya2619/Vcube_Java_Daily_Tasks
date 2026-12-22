package com.logicalstatements.ifelse;
/*Problem: Maximum of three numbers without using comparison shortcuts
You are given three integers a, b, and c.

Find the second-largest distinct number among them.

Rules:
- Use only if-else statements.
- Do not use arrays.
- Do not use sorting.
- Do not use Math.max() or Math.min().
- Handle duplicate values.
- If all three numbers are equal, print No second largest number.
Test cases
Input (a, b, c)	Expected output
10, 20, 30		20
30, 10, 20		20
10, 30, 10		10
25, 25, 20		20
15, 15, 15		No second largest number
-5, -10, -2		-5*/
import java.util.Scanner;

public class SecondLargestNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value:");
		int a=sc.nextInt();
		System.out.println("enter b value:");
		int b=sc.nextInt();
		System.out.println("enter c value:");
		int c=sc.nextInt();
		int largest=0;
		int secondlargest = 0;
		if(a>=b &&a>=c) {
			largest=a;
		}
		else if(b>=a &&b>=c) {
			largest=b;
		}
		else {
			largest=c;
		}
		if((largest>=b && b<=largest)) {
			
			if((largest>=a && largest<=a)) {
				secondlargest=a;
			}
			else {
				secondlargest=c;
			}
			secondlargest=b;
		}
		System.out.println("second largest element :"+secondlargest);
	}

}
