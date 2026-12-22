package com.vcubelabtask;

import java.util.Scanner;

/*2. Student Grading System: Take marks (0–100) as input and assign a grade:
        • 90–100: Grade A
        • 80–89: Grade B
        • 70–79: Grade C
        • 60–69: Grade D
        • Below 60: Fail
        • Also handle invalid input
          (less than 0 or greater than 100)*/
public class StudentGradingSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks: ");
		int marks=sc.nextInt();
		if(marks>100 || marks<0) {
			System.out.println("Invalid Input");
		}
		else if(marks<=100 && marks>=90) {
			System.out.println("Grade A");
		}
		else if(marks<=89 && marks>=80) {
			System.out.println("Grade B");
		}
		else if(marks<=79 && marks>=70) {
			System.out.println("Grade C");
		}
		else if(marks<=69 && marks>=60) {
			System.out.println("Grade D");
		}
		else if(marks<60) {
			System.out.println("fail");
		}
//		else {
//			System.out.println("");
//		}

	}

}
