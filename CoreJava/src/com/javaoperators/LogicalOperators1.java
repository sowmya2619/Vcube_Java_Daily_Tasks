package com.javaoperators;
/*
 * Logical operators are also known ad conditional operators 
 * AND-&& OR-|| NOT-!*/
public class LogicalOperators1 {

	public static void main(String[] args) {
		System.out.println(true && true);//in and condition one condition is false the second exp
		System.out.println(true && false);// cannot be checked it considered as a dead code
		System.out.println(false && true);
		System.out.println(false && false);
		System.out.println("---------------------------------");
		System.out.println(true || true);//in or condition one condition is true the second exp
		System.out.println(true || false);// cannot be checked it considered as a dead code
		System.out.println(false || true);
		System.out.println(false || false);
		System.out.println("---------------------------------");
		System.out.println(!true);
		System.out.println(!false);
		

	}

}
