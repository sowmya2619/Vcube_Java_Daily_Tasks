package com.vcubelabtask;
/*Declare "a = 25, b = 15, c = 10". 
 * Using relational and logical operators, check whether "a > b" and "b > c".
 * Display the boolean result*/
public class CheckingAandBValues {

	public static void main(String[] args) {
		int a=25;
		int b=15;
		int c=10;
		// res=(a>b)?(a>c?a:c):(b>a)?(b>c?b:c);
		boolean res=(a>b)&&(b>c);
		System.out.println(res);
		
	}

}
