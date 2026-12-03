package com.javaintro;

public class Student {
	static String college_name = "GVPCEW";
	static int collge_id = 32;
	int roll_number;
	String student_name;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 100;
		System.out.println(a);
		String college_name = "GVPA";
		int collge_id = 32;

		Student rk = new Student();
		rk.roll_number = 1;
		rk.student_name = "Rakesh";
		System.out.println("College Name : " + college_name);
		System.out.println("College ID : " + collge_id);

		System.out.println("College Name : " + Student.college_name);
		System.out.println("College ID : " + Student.collge_id);
		System.out.println("Rolle Number :" + rk.roll_number);
		System.out.println("STudent Name : " + rk.student_name);
		
//		W: The static field Student.college_name should be accessed in a static way(by using class name)
		System.out.println("College Name : " + rk.college_name);
		System.out.println("College ID : " + rk.collge_id);
		
		Student vr = null;
		System.out.println(vr.college_name);//Vcube 
		System.out.println(vr.collge_id);//123
		
		//System.out.println(vr.roll_number);//NPE : NullPointerException : null dot any Operation is NPE
		//System.out.println(vr.student_name);//

	}

}
