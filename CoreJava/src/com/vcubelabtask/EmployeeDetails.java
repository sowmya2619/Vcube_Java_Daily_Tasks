package com.vcubelabtask;

public class EmployeeDetails {
	String EmployeeName;
	double Salary;
	static String CompanyName="TCS";

	public static void main(String[] args) {
		EmployeeDetails e=new EmployeeDetails();
		e.EmployeeInfo();
		EmployeeDetails e1=new EmployeeDetails("Ravi");
		e1.EmployeeInfo();
		EmployeeDetails e2=new EmployeeDetails("Rahul",20000);
		e2.EmployeeInfo();

	}
	EmployeeDetails(){
		System.out.println("no-arg constructor");
		EmployeeName="Ravi";
		Salary=10000;
		this("unknown");
		
	}
	
	EmployeeDetails(String EmployeeName){
		System.out.println("One arg constructor");
		this(EmployeeName,10000);
	}
	EmployeeDetails(String EmployeeName,double Salary){
		System.out.println("Two arg constructor");
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
		
	
	}
	void EmployeeInfo() {
		System.out.println("EmployeeName: "+EmployeeName);
		System.out.println("EmployeeSalary: "+Salary);
		System.out.println("CompanyName :"+CompanyName);
		System.out.println("----------------------------------");
	}
	

}
