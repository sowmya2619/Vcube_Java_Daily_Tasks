package com.languagefundamentals.methods;

public class StudentInformation {

    void displayStudentDetails(int studentId, String studentName,
                               String department, double cgpa) {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);

    }

    public static void main(String[] args) {

        StudentInformation student = new StudentInformation();

        student.displayStudentDetails(101, "Sowmya", "CSE", 9.05);

    }
}