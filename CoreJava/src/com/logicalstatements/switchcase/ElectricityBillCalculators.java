package com.logicalstatements.switchcase;

import java.util.Scanner;

/*
 * Scenario:

An electricity department wants to develop a simple application to
identify different types of electricity connections and calculate their electricity bills.

When a customer visits the electricity office, 
the application should ask them to select their connection type.

Connection types:
Choice	Connection type	Rate per unit
1	Domestic	₹3
2	Commercial	₹7
3	Industrial	₹10
4	Agricultural	₹2
Requirements:
1. Accept the connection type from the customer.
2. Use switch case to identify the connection.
3. Ask the customer to enter consumed electricity units.
4. Calculate the bill using the selected rate.
5. Display the connection type, consumed units, rate per unit, and total bill.
6. If the customer enters an invalid connection type, display an error message.
7. Electricity units must be greater than zero.
Sample input:
Select Connection Type:
1. Domestic
2. Commercial
3. Industrial
4. Agricultural

Enter choice: 1
Enter consumed units: 150


Expected output:
Connection Type: Domestic
Consumed Units: 150
Rate Per Unit: 3
Total Bill: Rs.450*/
public class ElectricityBillCalculators {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Domestic");
        System.out.println("2. Commercial");
        System.out.println("3. Industrial");
        System.out.println("4. Agricultural");

        System.out.print("Enter connection type: ");
        int choice = sc.nextInt();

        System.out.print("Enter consumed units: ");
        int units = sc.nextInt();

        double rate = 0;
        String connection = "";

        switch (choice) {
            case 1:
                connection = "Domestic";
                rate = 3;
                break;

            case 2:
                connection = "Commercial";
                rate = 7;
                break;

            case 3:
                connection = "Industrial";
                rate = 10;
                break;

            case 4:
                connection = "Agricultural";
                rate = 2;
                break;

            default:
                System.out.println("Invalid Connection Type");
                sc.close();
                return;
        }

        if (units <= 0) {
            System.out.println("Invalid Units");
        } else {
            double bill = units * rate;

            System.out.println("Connection: " + connection);
            System.out.println("Units: " + units);
            System.out.println("Rate: Rs." + rate);
            System.out.println("Total Bill: Rs." + bill);
        }

        sc.close();
    }
}
