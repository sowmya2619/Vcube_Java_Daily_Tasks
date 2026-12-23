package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Problem statement
Given three integers a, b, and c, representing the coefficients of a quadratic equation:
\[
ax^2+bx+c=0
\]

Determine the nature of its roots using the discriminant:
\[
D=b^2-4ac
\]

Your program must follow these conditions:
1. If a == 0, print Not a Quadratic Equation.
2. If D > 0, print Two Distinct Real Roots.
3. If D == 0, print Two Equal Real Roots.
4. If D < 0, print Two Complex Roots.
Examples
a	b	c	Expected output
1	5	6	Two Distinct Real Roots
1	2	1	Two Equal Real Roots
1	2	5	Two Complex Roots
0	5	6	Not a Quadratic Equation
2	4	2	Two Equal Real Roots
1	0	1	Two Complex Roots
Constraints
- Use Java if-else.
- Do not use loops.
- Do not use arrays.
- Do not use Math.sqrt().
- Use the discriminant formula.
- Consider using long for the discriminant to reduce overflow risk.
 * */
public class NatureOfRoots {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter vallue of a :");
		int a=sc.nextInt();
		System.out.println("Enter vallue of b :");
		int b=sc.nextInt();
		System.out.println("Enter vallue of c :");
		int c=sc.nextInt();
		int d=b*b-(4*a*c);
		if(a==0) {
			System.out.println("Not a Quadratic Equation.");
		}
		else if(d>0){
			System.out.println("Two Distinct Real Roots.");
		}
		else if(d==0) {
			System.out.println("Two Equal Real Roots.");
		}
		else if(d<0) {
			System.out.println("Two Complex Roots.");
		}
	}

}
