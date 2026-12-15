package com.javaintro;

class A {
	B b;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called From class A ");
	}
}

class B {
	A a;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called From class B ");
	}
}

	//Driver class 
	public class IslandofIsolation {

		public static void main(String[] args) {
			System.out.println("main method started ");

			A objA = new A();
			B objB = new B();

			objA.b = objB;
			objB.a = objA;

			objA = null;
			objB = null;

			System.gc();

			System.out.println("main method ended ");

		}

	}