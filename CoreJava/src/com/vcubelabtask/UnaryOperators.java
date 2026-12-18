package com.vcubelabtask;

public class UnaryOperators {

	public static void main(String[] args) {
		int a=15;
		int b=18;
		int c=19;
		//int res=(a*a++)+(--a)+(b--)-(--b*b)+(c*c++);
		System.out.println(a*a++);
		System.out.println(a);
		System.out.println(--a);
		System.out.println(b--);
		System.out.println("--b*b:"+(--b*b));
		
		//System.out.println(res);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

	}

}
