package com.languagefundamentals.constructors;

public class StudentConstructor {
	int id;
	String name;
	StudentConstructor(){
		System.out.println("no arg constructor called");
	}
	StudentConstructor(int id,String name){
		System.out.println("parametrized constructor called");
		this.id=id;
		this.name=name;
	}
	public static void main(String args[]) {
		StudentConstructor def=new StudentConstructor();
		
		System.out.println("main method started");
		StudentConstructor def1=new StudentConstructor(101,"rahul");
	}

}
