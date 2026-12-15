package com.javaoperators;

import java.util.Scanner;

//Arithmetic Operators in Java(+,-,*,/,%)
public class ArithmeticOperators1 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("Addition of Two numbers"+a+" "+b+"is:"+(a+b));//a+b returns if 10+5=15
		System.out.println("Subtraction of Two numbers"+a+" "+b+"is:"+(a-b));//a-b returns 10-5=5
		System.out.println("Multiplication of Two numbers"+a+" "+b+"is:"+(a*b));//a*b returns 10*5=50
		System.out.println("Division of Two numbers"+a+" "+b+"is:"+(a/b));//a/b returns 10/5=2
		System.out.println("ModuloDivision of Two numbers"+a+" "+b+"is:"+(a%b));//a%b returns remainder 10%5=0
		//if we dosen't specify paranthesis it consider as a string for +a+b so the two values are concatinate together
		//if se dosen't specify () for subraction it returns compile time error because string cannot be subtracted with integer 
		String s1="hello";
		String s2="world";
		System.out.println("concatination :"+s1+s2);
		//System.out.println("subrraction"+s1-s2);//The operator - is undefined for the argument type(s) java.lang.String, java.lang.String
//		System.out.println("concatination"+s1*s2);//CE
//		System.out.println("concatination"+s1/s2);//CE
//		System.out.println("concatination"+s1%s2);//CE
	}

}
