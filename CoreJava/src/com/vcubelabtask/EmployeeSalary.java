package com.vcubelabtask;

public class EmployeeSalary {

    static int nextEmployeeId = 1;

    int employeeId;
    String employeeName;
    String mobileNumber;
    String departmentName;
    double baseSalary;
    double totalSalary;
    int age;
    boolean active;
    String gender;
    double bonus;

    void setDetails(String name, String mobile, String department,
                    double baseSalary, int age,
                    boolean active, String gender, double bonus) {

        employeeId = nextEmployeeId++;

        employeeName = name;
        mobileNumber = mobile;
        departmentName = department;
        this.baseSalary = baseSalary;
        this.age = age;
        this.active = active;
        this.gender = gender;
        this.bonus = bonus;
    }

    void calculateTotalSalary() {

        totalSalary = baseSalary + bonus;
    }

    void printDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Department: " + departmentName);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Age: " + age);
        System.out.println("Active: " + active);
        System.out.println("Gender: " + gender);
        System.out.println("Bonus: " + bonus);

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        EmployeeSalary e1 = new EmployeeSalary();
        EmployeeSalary e2 = new EmployeeSalary();
        EmployeeSalary e3 = new EmployeeSalary();

        e1.setDetails("Sowmya", "9000000001", "IT",
                30000, 23, true, "Female", 5000);

        e2.setDetails("Ravi", "9000000002", "HR",
                28000, 25, true, "Male", 4000);

        e3.setDetails("Priya", "9000000003", "Finance",
                35000, 27, false, "Female", 6000);

        e1.calculateTotalSalary();
        e2.calculateTotalSalary();
        e3.calculateTotalSalary();

        e1.printDetails();
        e2.printDetails();
        e3.printDetails();
    }
}