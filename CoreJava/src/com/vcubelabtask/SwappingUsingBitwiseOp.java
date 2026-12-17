package com.vcubelabtask;
/*Write a Java program to swap two integer numbers without using a temporary variable.
 *  Use bitwise operator to swap the values. 
 * Read two numbers from the user and display the values before and after swapping.*/
import java.util.Scanner;

public class SwappingUsingBitwiseOp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a value:");
		int a=sc.nextInt();
		System.out.print("Enter b value:");
		int b=sc.nextInt();
		System.out.println("a value befor swapping:"+a);
		System.out.println("b value befor swapping:"+b);
//		a=(a|b)-b;
//		b=(a|b)-a;
		System.out.println("---------------------------------");
		System.out.println("a value after swapping:"+((a|b)^a));
		System.out.println("b value after swapping:"+((a|b)^b));

	}

}
