package com.languagefundamentals;

public class StaticVariables {

    static int count = 0;

    {
        count++;
    }

    public static void main(String[] args) {

        StaticVariables a = new StaticVariables();
        StaticVariables b = new StaticVariables();
        StaticVariables c = new StaticVariables();

        System.out.println("Object count: " + count);
    }
}