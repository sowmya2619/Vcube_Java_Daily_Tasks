package com.languagefundamentals.methods;

import java.util.Scanner;

/*
 * 13. Student Average Calculator

A student scores marks in five subjects.

Create a method that accepts five subject marks and calculates the total and average.*/

public class StudentAvgCal {
	int[] marks=new int[5];
	double average;
	double totalMarks=0;
	static Scanner sc=new Scanner(System.in);
	static StudentAvgCal sac=new StudentAvgCal();

	public static void main(String[] args) {
		System.out.println("Student Average Marks Calculator");
		sac.setMarks();
		System.out.println(sac.averageMarks());
		
	}
	void setMarks() {
		System.out.println("Enter Student Marks in each Subject:");
		for(int i=0;i<5;i++) {
			System.out.println("Marks in Subject"+i+":");
			sac.marks[i]=sc.nextInt();
		}
		
	}
	double averageMarks() {
		for(int i=0;i<5;i++) {
			sac.totalMarks+=sac.marks[i];
		}
		return sac.totalMarks/5;
		
	}
	

}
