package com.vcubelabtask;

public class CalculatorMethods {

    int a = 20;
    int b = 5;

    void addition() {

        System.out.println("Addition: " + (a + b));
    }

    void subtraction() {

        System.out.println("Subtraction: " + (a - b));
    }

    void multiplication() {

        System.out.println("Multiplication: " + (a * b));
    }

    void division() {

        System.out.println("Division: " + (a / b));
    }

    public static void main(String[] args) {

        CalculatorMethods obj = new CalculatorMethods();

        obj.addition();
        obj.subtraction();
        obj.multiplication();
        obj.division();
    }
}