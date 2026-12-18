package com.javaoperators;

public class InstanceOfOperator {

	public static void main(String[] args) {
		Integer a=10;
		String s1;
		//System.out.println(s1 instanceof String);
		System.out.println(null instanceof Object);
		System.out.println(null instanceof Integer);
		System.out.println(null instanceof Number);
		System.out.println(null instanceof StringBuilder);
		System.out.println(a instanceof Object);
		System.out.println(a instanceof Integer);
		System.out.println(a instanceof Number);
		System.out.println(null instanceof StringBuffer);
	}

}
