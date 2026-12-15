package com.languagefundamentals.constructors;

/*4. Employee Salary Details
Create an Employee class with:
- Employee ID
- Employee Name
- Basic Salary
- Department
Requirements:
- Initialize an employee using a no-argument constructor.
- Initialize another employee using a parameterized constructor.
- Calculate and display the annual salary.*/
public class EmployeeSalary {
	 Integer EmployeeId;
	String EmployeeName;
	Double BasicSalary;
	String Department;
	EmployeeSalary(){
		EmployeeId=101;
		EmployeeName="Akon";
		BasicSalary=10000.00;
		Department="Sales";
	}
	EmployeeSalary(Integer EmployeeId,String EmployeeName,Double BasicSalary,String Department){
		this.EmployeeId=EmployeeId;
		this.EmployeeName=EmployeeName;
		this.BasicSalary=BasicSalary;
		this.Department=Department;	
	}
	 void main(String[] args) {
		EmployeeSalary ob1=new EmployeeSalary();
		display();
		EmployeeSalary ob2=new EmployeeSalary(102,"bkon",20000.00,"manager");
		display();
		System.out.println("Annual Salary"+(ob1.BasicSalary+ob2.BasicSalary));

	}
	 
		 void display() {
	
		System.out.println(EmployeeId);
		System.out.println(EmployeeName);
		System.out.println(BasicSalary);
		System.out.println(Department);
	}

}
