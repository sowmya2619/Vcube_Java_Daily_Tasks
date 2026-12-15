package com.languagefundamentals.constructors;
public class WithOutThis {
	int rollno;
	String name;
	int marks;
	WithOutThis(){
		System.out.println("no arg constructor");
	}
	WithOutThis(int rollno){
		rollno=rollno;//jvm will get confuse because of naming convention to avoid this use this keyword
	}
	WithOutThis(int r,String n){
		rollno=r;
		name=n;
	}
	
	public static void main(String args[]) {
		WithOutThis ob1=new WithOutThis();
		WithOutThis ob2=new WithOutThis(011,"ram");
		ob2.display();
		WithOutThis ob3=new WithOutThis(011);
		ob3.display();
		
	}
	void display() {
		System.out.println("rollno:"+rollno);
		System.out.println("Name:"+name);
	}

}
