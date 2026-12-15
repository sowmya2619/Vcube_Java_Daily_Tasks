package com.javaoperators;
/*4. Student Marks Management
   A student scores 85, 92, 78, 88 and 95 in five subjects. 
   Calculate total marks, average and percentage.*/
public class StudentMarksManagement {

	public static void main(String[] args) {
		double totalMarks=85+92+78+88+95;
		double avg=totalMarks/5;
		double per=(totalMarks/500)*100;
		System.out.println("TotalMarks :"+totalMarks);
		System.out.println("Average Marks :"+avg);
		System.out.println("Percentage of the Marks :"+per);

	}

}
