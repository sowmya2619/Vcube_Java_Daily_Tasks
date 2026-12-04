package com.languagefundamentals.methods;

import java.util.Scanner;

/*
 * 12. Salary Calculator

An employee receives basic salary, HRA, and DA.

Create a method that accepts these three values and calculates the gross salary.

Formula:

Gross Salary = Basic Salary + HRA + DA*/
public class SalaryCalculator {
	static Scanner sc=new Scanner(System.in);
	double basicSal;
	double HRA;
	double DA;
	
	static SalaryCalculator sc1=new SalaryCalculator();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter basic sal :");
		sc1.basicSal=sc.nextDouble();
		
		System.out.println("enter HRA :");
		sc1.HRA=sc.nextDouble();
		
		System.out.println("enter DA :");
		sc1.DA=sc.nextDouble();
		double finalSal = sc1.grossSal(
	            sc1.basicSal,
	            sc1.HRA,
	            sc1.DA
	        );
		System.out.println("Final Gross Salary :"+finalSal);
		
		
		/*System.out.println(sc1.basicSal(sc1.basicSal));
		System.out.println(sc1.getHRA(sc1.HRA));
		System.out.println(sc1.getDA(sc1.DA));
		  
		/*double finalSal=sc1.basicSal+sc1.HRA+sc1.DA;
		System.out.println(finalSal);
		
		/*sc.next();
		
		System.out.println(sc1.grossSal());*/
		return;

	}
	double basicSal(double basicSal) {
		return sc.nextDouble();
	}
	double getHRA(double HRA) {
		return sc.nextDouble();
	}
	double getDA(double DA) {
		return sc.nextDouble();
	}
    double grossSal(double basicSal, double HRA, double DA) {

        return basicSal + HRA + DA;
    }

}
