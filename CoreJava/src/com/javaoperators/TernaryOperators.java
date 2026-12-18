package com.javaoperators;

public class TernaryOperators {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		int c=30;
		int res=(a>b)?(a>c?a:c):(b>c?b:c);
		System.out.println(res);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

	}

}
