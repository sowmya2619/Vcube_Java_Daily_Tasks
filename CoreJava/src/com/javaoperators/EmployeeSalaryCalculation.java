package com.javaoperators;

/*Employee Salary Calculator

An employee has a basic salary of ₹25,000. Calculate:
- HRA = 20% of basic salary.
- DA = 15% of basic salary.
- PF = 12% of basic salary.
- Calculate gross salary and net salary.*/
public class EmployeeSalaryCalculation {
	 final int basicSalary=25000;
	static EmployeeSalaryCalculation o1=new EmployeeSalaryCalculation();
	public static void main(String[] args) {
		System.out.println("Basic Salary :"+o1.basicSalary);
		System.out.println("HRA :"+o1.hra());
		System.out.println("DA :"+o1.da());
		System.out.println("PF :"+o1.pf());
		System.out.println("Gross Salary :"+o1.grossSalary(o1.hra(),o1.da(),o1.pf()));
		

	}
	double hra() {
		return basicSalary*20/100;
	}
	double da() {
		return basicSalary*15/100;
	}
	double pf() {
		return basicSalary*12/100;
	}
	double grossSalary(double hrs,double da,double pf) {
		return hra()+da()+pf();
	}

}
