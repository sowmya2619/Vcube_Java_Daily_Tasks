package com.vcubelabtask;

public class StudentDetails {

    String name;
    int rollNo;
    String batch;
    String mobile;
    String college;

    static StudentDetails s1;
    static StudentDetails s2;

    static void setDetails() {

        s1 = new StudentDetails();

        s1.name = "Sowmya";
        s1.rollNo = 101;
        s1.batch = "81";
        s1.mobile = "9000000001";
        s1.college = "GVPCEW";

        s2 = new StudentDetails();

        s2.name = "Student Two";
        s2.rollNo = 102;
        s2.batch = "81";
        s2.mobile = "9000000002";
        s2.college = "GVPCEW";
    }

    void printDetails() {

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Batch: " + batch);
        System.out.println("Mobile: " + mobile);
        System.out.println("College: " + college);

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        setDetails();

        s1.printDetails();
        s2.printDetails();
    }
}