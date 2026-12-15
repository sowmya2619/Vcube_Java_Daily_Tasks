package com.languagefundamentals;

public class Employee {

    // Static + primitive
    static int org_id = 555;

    // Static + object
    static String org_name = "Vcube";

    // Instance + primitive
    int emp_id;

    // Instance + object
    String emp_name;

    public static void main(String[] args) {

        // Local + primitive
        double employee_salary = 100000.00;

        // Local + object
        String designation = "Associate Software";

        int org_id = 666;

        String org_name = "VSS";

        // Accessing static data directly
        System.out.println("Organization name : " + org_name);

        System.out.println("Organization ID : " + org_id);

        // Accessing static data using class name
        System.out.println("Organization name : " + Employee.org_name);

        System.out.println("Organization ID : " + Employee.org_id);

        Employee emp1 = new Employee();

        // Accessing static data using object reference
        System.out.println("Org ID : " + emp1.org_id);

        System.out.println("Org Name : " + emp1.org_name);

        System.out.println("----------static data----------------");

        Employee emp2 = null;

        // Static data can be accessed using null reference
        System.out.println("Org ID : " + emp2.org_id);

        System.out.println("Org Name : " + emp2.org_name);

        System.out.println("--------------------------------------");

        // Accessing instance data using object reference
        emp1.emp_id = 101;

        emp1.emp_name = "Rahul";

        System.out.println("Employee ID : " + emp1.emp_id);

        System.out.println("Employee Name : " + emp1.emp_name);

    }
}