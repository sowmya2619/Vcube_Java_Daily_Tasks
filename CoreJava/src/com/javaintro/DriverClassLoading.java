package com.javaintro;

public class DriverClassLoading {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("DriverClassLoading started ");

		// Bootstrap class loader loaded below two classes from Java Home
		
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));

		System.out.println("DriverClassLoading ende ");

	}

}
