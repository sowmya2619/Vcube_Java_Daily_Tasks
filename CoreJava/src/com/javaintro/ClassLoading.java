package com.javaintro;

public class ClassLoading {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("ClassLoading started ");

		// Bootstrap class loader loaded below two classes from Java Home
		System.out.println(Class.forName("java.lang.String"));
		System.out.println(Class.forName("java.lang.System"));

		// Application class loader loaded below two classes from Class
//		path
		System.out.println(Class.forName("com.javaintro.HelloWorld"));
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));


		System.out.println("ClassLoading ende ");

	}

}
