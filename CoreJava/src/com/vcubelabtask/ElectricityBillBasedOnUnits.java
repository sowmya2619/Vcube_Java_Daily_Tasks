package com.vcubelabtask;

import java.util.Scanner;

/*1. Calculate the total electricity bill based on units consumed:
      • First 50 units: ₹0.50/unit
      • Next 100 units (51–150): ₹0.75/unit
      • Next 100 units (151–250): ₹1.20/unit
      • Above 250 units: ₹1.50/unit
*/
public class ElectricityBillBasedOnUnits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Electricity cases: ");
		System.out.println("1.0-50");
		System.out.println("2.51-150");
		System.out.println("3.151-250");
		System.out.println("4.250above");
		int cases=sc.nextInt();
		System.out.println("Enter Electricity unit: ");
		int unit=sc.nextInt();
		double cost=1;
		switch(cases) {
		case 1:
			
			if(unit > 0 || unit <=50) {
				cost=0.50*unit;
			}
			System.out.println("Cost for "+unit+" Units: "+cost);
			break;
		case 2:
			if(unit > 50 || unit <=150) {
				cost=0.75*unit;
			}
			System.out.println("Cost for "+unit+" Units: "+cost);
			break;
		case 3:
			if(unit > 150 || unit <=250) {
				cost=1.20*unit;
			}
			System.out.println("Cost for "+unit+" Units: "+cost);
			break;
		case 4:
			if(unit > 250) {
				cost=1.50*unit;
			}
			System.out.println("Cost for "+unit+" Units: "+cost);
			break;
		default:
			System.out.println("No case for app ");
		}
		

	}

}
