package com.languagefundamentals.constructors;


/*Create a Student class with studentName and rollNo. Initialize using a no-arg constructor.*/

public class StudentDetails {
	int rollNo;
	String name;
	StudentDetails(){
		rollNo=022;
		name="ram";
	}

	public static void main(String[] args) {
		StudentDetails ob1=new StudentDetails();
		ob1.display();
	}
	void display() {
		System.out.println("RollNo:"+rollNo);
		System.out.println("StudentName:"+name);
	}

}
