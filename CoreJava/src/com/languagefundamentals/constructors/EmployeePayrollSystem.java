
package com.languagefundamentals.constructors;

public class EmployeePayrollSystem {

    Integer EmployeeId;
    String EmployeeName;

    EmployeePayrollSystem(Integer EmployeeId, String EmployeeName) {
        this.EmployeeId = EmployeeId;
        this.EmployeeName = EmployeeName;
    }

    public static void main(String[] args) {

        PermanentEmployee o2 = new PermanentEmployee();

        o2.employeeDetails();
    }
}

class PermanentEmployee extends EmployeePayrollSystem {

    Double Salary;
    String Department;

    PermanentEmployee() {
        this(101, "Akon", 20000.00, "IT");
    }

    PermanentEmployee(Integer EmployeeId, String EmployeeName,
                      Double Salary, String Department) {

        super(EmployeeId, EmployeeName);

        this.Salary = Salary;
        this.Department = Department;
    }

    Double annualSal() {
        return Salary * 12;
    }

    void employeeDetails() {

        System.out.println("EmployeeId : " + EmployeeId);
        System.out.println("EmployeeName : " + EmployeeName);
        System.out.println("Monthly Salary : " + Salary);
        System.out.println("Annual Salary : " + annualSal());
        System.out.println("Employee Department : " + Department);
    }
}
