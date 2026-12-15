package com.languagefundamentals;

public class VariableCopying {

    static int a = 100;

    public static void main(String[] args) {

        int a = 200;

        System.out.println(a);

        System.out.println(VariableCopying.a);
    }
}