package com.languagefundamentals;

public class VariableClassification {

    // Static primitive
    static int a = 100;

    // Static reference
    static String name = "Java";

    // Instance primitive
    int b = 200;

    // Instance reference
    String college = "GVPCEW";

    public static void main(String[] args) {

        // Local primitive
        double salary = 25000.50;

        // Local reference
        String designation = "Java Developer";

        System.out.println("Static primitive: " + a);
        System.out.println("Static reference: " + name);

        VariableClassification obj = new VariableClassification();

        System.out.println("Instance primitive: " + obj.b);
        System.out.println("Instance reference: " + obj.college);

        System.out.println("Local primitive: " + salary);
        System.out.println("Local reference: " + designation);
    }
}