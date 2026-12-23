package com.logicalstatements.switchcase;

import java.util.Scanner;

public class Months {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number: ");
        int month = sc.nextInt();

        switch (month) {
            case 1,2:
            		if(month==1) {
                System.out.println("January- Winter");
            		}
            		else if(month==2) {
            			System.out.println("February - Winter");
            		}
                break;
            case 3,4,5:
            		if(month==3) {
            			System.out.println("March - Summer");
                	}
                	else if(month==4) {
                		System.out.println("April - Summer");
                	}
                	else if(month==5) {
                		System.out.println("May - Summer");
                	}
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                System.out.println("Monsoon");
                break;

            case 10:
            case 11:
                System.out.println("Autumn");
                break;

            case 12:
                System.out.println("December - Winter");
                break;

            default:
                System.out.println("Invalid Month");
        }

        sc.close();
    }
}

