package com.languagefundamentals.methods;

import java.util.Scanner;

public class EmployeeIntroduction {

    void displayEmployeeDetails(int employeeId, String employeeName,
                                String designation, double salary) {

        System.out.println("\n----- Employee Details -----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine(); // Consume the leftover newline

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        EmployeeIntroduction employee = new EmployeeIntroduction();

        employee.displayEmployeeDetails(id, name, designation, salary);

        sc.close();

    }
}