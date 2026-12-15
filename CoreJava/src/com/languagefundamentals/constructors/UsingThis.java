package com.languagefundamentals.constructors;

public class UsingThis {
	int a,b,c;
	public static void main(String args[]) {
		UsingThis ob1=new UsingThis();
		ob1.info();
		UsingThis ob2=new UsingThis(10);
		ob2.info();
		UsingThis ob3=new UsingThis(10,20);
		ob3.info();
		UsingThis ob4=new UsingThis(10,20,30);
		ob4.info();
		
		
	}
	UsingThis(){
		System.out.println("no arg constructor");
	}
	UsingThis(int a){
		System.out.println("One arg constructor");
		this.a=a;
	}
	UsingThis(int a,int b){
		System.out.println("Two arg constructor");
		this.a=a;
		this.b=b;
	}
	UsingThis(int a,int b,int c){
		System.out.println("Three arg constructor");
		this.a=a;
		this.b=b;
		this.c=c;
	}
	void info() {
		System.out.println("value of a :"+a);
		System.out.println("value of b :"+b);
		System.out.println("value of c :"+c);
	}

}
