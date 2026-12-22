package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Advanced DSA – Challenge 4: Triangle Classification
Difficulty: Hard
Problem statement
You are given three integers a, b, and c, representing the three sides of a triangle.

Write a Java program to classify the triangle.

Conditions:
1. If any side is less than or equal to zero, print Invalid Triangle.
2. If the sum of any two sides is less than or equal to the third side,
 print Invalid Triangle.
3. If all three sides are equal, print Equilateral Triangle.
4. If exactly two sides are equal, print Isosceles Triangle.
5. If all three sides are different, print Scalene Triangle.
6. Additionally, if the triangle is right-angled, print Right-Angled 
Triangle instead of its normal classification.
Test cases
a	b	c	Expected output
5	5	5	Equilateral Triangle
5	5	8	Isosceles Triangle
3	4	5	Right-Angled Triangle
6	8	10	Right-Angled Triangle
4	5	6	Scalene Triangle
1	2	3	Invalid Triangle
0	4	5	Invalid Triangle
-3	4	5	Invalid Triangle
5	12	13	Right-Angled Triangle
Constraints
- Use only if-else.
- Do not use loops.
- Do not use arrays.
- Do not use sorting.
- Do not use Math.sqrt() or other built-in mathematical methods.
Bonus: Make sure your solution handles large integer values without 
overflow when checking the Pythagorean condition.*/
public class TriangleClassification {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		if(a<=0 && b<=0 && c<=0) {
			System.out.println("Invalid Triangle");
		}
		if((a+b)<=c && (b+c)<=a && (c+a)<=b) {
			System.out.println("Invalid Triangle");
		}
		if(a==b && b==c && c==a) {
			System.out.println("Equilateral Triangle");
		}
		else if(a==b && b==c) {
			System.out.println(" Isosceles Triangle");
		}
		else {
			System.out.println("Scalene Triangle");
		}
		int a1=a*a;
		int b1=b*b;
		int c1=c*c;
		if((a1+b1%c==0)||(b1+c1%a==0)||(a1+c1%b==0)) {
			System.out.println("Right-angle Triangle");
		}
		

	}

}
