package com.languagefundamentals.constructors;
/*
 * 1. Student Admission System

Create a Student class.

Fields:
- Student ID
- Student Name
- Department
- College Name
Requirements:
- A no-argument constructor initializes default student details.
- A parameterized constructor accepts student ID and name.
- Another constructor accepts all four fields.
- Reuse constructors using this() instead of repeating initialization logic.
- Print the constructor execution sequence.*/
public class StudentAdmissionSystem {
	Integer StudentId;
	String StudentName;
	String Department;
	String CollegeName;
	StudentAdmissionSystem(){
		System.out.println("no-arg constructor called");
		this(101,"anandh");
	}
	StudentAdmissionSystem(Integer StudentId,String StudentName){
		this(StudentId,StudentName,"CSE","GVPCEW");
	}
	public StudentAdmissionSystem(Integer studentId, String studentName, String department, String collegeName) {
		StudentId = studentId;
		StudentName = studentName;
		Department = department;
		CollegeName = collegeName;
	}
	public static void main(String[] args) {
		StudentAdmissionSystem o1=new StudentAdmissionSystem();
		o1.display();
		
	}
	void display() {
		System.out.println("StudentId :"+StudentId);
		System.out.println("StudentName :"+StudentName);
		System.out.println("Student Department :"+Department);
		System.out.println("CollegeName :"+CollegeName);
	}

}
