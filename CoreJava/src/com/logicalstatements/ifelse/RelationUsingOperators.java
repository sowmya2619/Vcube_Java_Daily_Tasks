package com.logicalstatements.ifelse;

import java.util.Scanner;

/*
 * Problem statement
Given three integers a, b, and c, determine their relationship using the following conditions:
1. If all three numbers are equal, print All Equal.
2. If exactly two numbers are equal, print which two are equal.
3. If all three are different:
   - If a + b == c, print A + B = C.
   - If a + c == b, print A + C = B.
   - If b + c == a, print B + C = A.
   - Otherwise, print No Sum Relationship.
Example test cases
A	B	C	Expected output
10	10	10	All Equal
10	10	20	A and B Equal
5	8	13	A + B = C
15	5	10	B + C = A
7	9	12	No Sum Relationship
Conditions
- Use nested if-else and else-if ladder.
- Do not use loops or arrays.
- Do not use sorting or Math.max().
- Handle negative and zero values too*/
public class RelationUsingOperators {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value:");
		int a=sc.nextInt();
		System.out.println("Enter b value:");
		int b=sc.nextInt();
		System.out.println("Enter c value:");
		int c=sc.nextInt();
		if(a==b && b==c && c==a) {
			System.out.println("All Equal");
		}
		else if(a==b && b==a && (a+b)==c) {
			System.out.println("A and B Equal");
		}
		else if((a+b)==c) {
			System.out.println("A + B = C");
		}
		else if(a==(b+c)) {
			System.out.println("B + C = A");
		}
		else {
			System.out.println("No Sum Relationship");
		}

	}

}
