package com.languagefundamentals.constructors;

public class ArithmaticUsingConstructorChaining {
	int a;
	int b;
	int c;
	public static void main(String[] args) {
		ArithmaticUsingConstructorChaining a=new ArithmaticUsingConstructorChaining();
		a.calInfo();
		ArithmaticUsingConstructorChaining a1=new ArithmaticUsingConstructorChaining(100);
		a1.calInfo();
		ArithmaticUsingConstructorChaining a2=new ArithmaticUsingConstructorChaining(100,200);
		a2.calInfo();
		ArithmaticUsingConstructorChaining a3=new ArithmaticUsingConstructorChaining(10,20,30);
		a3.calInfo();
	}
	ArithmaticUsingConstructorChaining(int a,int b,int c){
		System.out.println("three arg constructor:");
		this.a=a;
		this.b=b;
		this.c=c;
	}
	ArithmaticUsingConstructorChaining(int a,int b){
		System.out.println("two arg constructor:");
		this(a,b,30);
	}
	ArithmaticUsingConstructorChaining(int a){
		System.out.println("one arg constructor:");
		this(a,20);
	}
	ArithmaticUsingConstructorChaining(){
		System.out.println("default constructor:");
		this(10);
	}
	void calInfo() {
		System.out.println("Value of a: "+a);
		System.out.println("Value of b: "+b);
		System.out.println("Value of c: "+c);
		System.out.println("Addition of a,b: "+(a+b));
		System.out.println("Subtraction of a,b:"+(a-b));
		System.out.println("Multiplication of a,b:"+(a*b));
		System.out.println("Division of a,b:"+a/b);
		System.out.println("ModuloDivision of a,b:"+a%b);
		System.out.println("-----------------------------");
		
		
	}

}
