package com.logicalstatements.ifelse;

import java.util.Scanner;

public class StudentMarksAndGrade {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter marks to check grade:");
		int marks=sc.nextInt();
		char grade;
		if(marks<=100 &&marks>90) {
			grade='A';
			System.out.println("grade for "+marks+" marks is :"+grade);
		}
		else if(marks>=90 && marks>85) {
			grade='B';
			System.out.println("grade for "+marks+" marks is :"+grade);
		}
		else if(marks>=85 && marks>75) {
			grade='C';
			System.out.println("grade for "+marks+" marks is :"+grade);
		}
		else if(marks>=75 && marks>65) {
			grade='D';
			System.out.println("grade for "+marks+" marks is :"+grade);
		}
		else {
			grade='P';
			System.out.println("grade for "+marks+" marks is :"+grade);
		}
	}

}
