package com.vcubelabtask;

/*
 Create an "Employee" class with "employeeId", "employeeName", and "salary".
 Create a parameterized constructor and a copy constructor to copy the details 
 of an existing employee into a new object. 
 Generate a unique employee ID for every new object using a static counter.*/

public class EmployeeInfo {
	static int count = 0;
	{
		count++;
	}
	Integer employeeId;
	String employeeName;
	Double salary;

	EmployeeInfo( String employeeName, Double salary) {
		this.employeeId = count;
		this.employeeName = employeeName;
		this.salary = salary;
	}

	EmployeeInfo(EmployeeInfo ob2){
		this.employeeId=ob2.employeeId;
		this.employeeName=ob2.employeeName;
		this.salary=ob2.salary;
	}
	EmployeeInfo() {
		this.employeeId=count;
	}

	public static void main(String[] args) {
		EmployeeInfo ob1 = new EmployeeInfo( "Ram", 10000.00);
		ob1.display();
		EmployeeInfo ob2 = new EmployeeInfo();
		ob2.display();
		EmployeeInfo ob3=new EmployeeInfo(ob2);
		ob3.display();
		 
	}

	void display() {
		System.out.println("Empoyee Id:" + employeeId);
		System.out.println("Employee Name:" + employeeName);
		System.out.println("Eployee salary :" + salary);
		System.out.println("------------------------");
	}

}
