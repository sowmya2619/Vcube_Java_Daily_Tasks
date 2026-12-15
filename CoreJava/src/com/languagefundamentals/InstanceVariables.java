package com.languagefundamentals;

public class InstanceVariables {

    int empId;
    String empName;

    public static void main(String[] args) {

        InstanceVariables e1 = new InstanceVariables();

        InstanceVariables e2 = new InstanceVariables();

        e1.empId = 101;
        e1.empName = "Rahul";

        e2.empId = 102;
        e2.empName = "Sowmya";

        System.out.println(e1.empId);
        System.out.println(e1.empName);

        System.out.println(e2.empId);
        System.out.println(e2.empName);
    }
}