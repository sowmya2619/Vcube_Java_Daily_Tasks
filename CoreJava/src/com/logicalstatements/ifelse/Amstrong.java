package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Problem statement
A three-digit number is called an Armstrong number if the sum of the cubes of its digits equals the original number.

For example:

\(153 = 1^3 + 5^3 + 3^3 = 153\)

Write a Java program to classify a given integer n according to these rules:
1. If n is not a positive three-digit number, print Invalid Number.
2. If it is an Armstrong number, print Armstrong Number.
3. Otherwise, print Not an Armstrong Number.
Examples
Input	Output
153	Armstrong Number
370	Armstrong Number
371	Armstrong Number
407	Armstrong Number
100	Not an Armstrong Number
200	Not an Armstrong Number
99	Invalid Number
1000	Invalid Number
-153	Invalid Number
Constraints
- Use only if-else.
- Do not use loops.
- Do not use arrays or strings.
- Do not use built-in mathematical methods.
- Extract digits using % and /.*/
public class Amstrong {
	static int count=0;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number to check Amstrong or not:");
		int n=sc.nextInt();
		if(count>=0) {
			if(n<0) {
				System.out.println(+n+" Negative number");
			}
			int n1=n%10;
			count++;
			int n2=n/10;
			count++;
			int n3=n2/10;
			n2=n2%10;
			if(n3==0) {
				count--;
			}
			count++;
			if(count==3) {
				System.out.println(+n+"  is valid number");
			}
			else if(count>3 ||count<3){
				System.out.println(+n+"  is not valid number");
			}
			int n11=n1*n1*n1;
			int n22=n2*n2*n2;
			int n33=n3*n3*n3;
			int totalsum=n11+n22+n33;
			if(totalsum==n) {
				System.out.println("Amstrong number");
			}
			else {
				System.out.println("not a amstrong number");
			}
//			System.out.println(n1*n1*n1);
//			System.out.println(n2*n2*n2);
//			System.out.println(n3*n3*n3);
		}

	}

}
