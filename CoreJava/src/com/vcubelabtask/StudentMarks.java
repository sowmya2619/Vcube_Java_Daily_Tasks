package com.vcubelabtask;

import java.util.Scanner;

/*Write a Java program to calculate the total and average 
 * marks of a student in three subjects using arithmetic operators.*/
public class StudentMarks {

	public static void main(String[] args) {
		int marks[]=new int[3];
		int totalMarks=0;
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<3;i++) {
			System.out.print("Enter marks in sub"+i+":");
			marks[i]=sc.nextInt();
		}
		for(int i=0;i<3;i++) {
			totalMarks+=marks[i];
		}
		System.out.println("toatl marks in 3 subjects:"+totalMarks);
		int avg=totalMarks/3;
		System.out.println("average marks in 3 subjects: "+avg);

	}

}
