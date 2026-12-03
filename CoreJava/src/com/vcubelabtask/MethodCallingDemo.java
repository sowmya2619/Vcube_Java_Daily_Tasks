package com.vcubelabtask;

public class MethodCallingDemo {

    public static void main(String[] args) {

        System.out.println("Main method started");

        method1();

        System.out.println("Main method ended");
    }

    static void method1() {

        System.out.println("Method 1 called");

        method2();
        method3();
    }

    static void method2() {

        System.out.println("Method 2 called");
    }

    static void method3() {

        System.out.println("Method 3 called");
    }
}