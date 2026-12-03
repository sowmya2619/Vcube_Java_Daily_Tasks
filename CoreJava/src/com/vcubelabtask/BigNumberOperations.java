package com.vcubelabtask;

import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigNumberOperations {

    public static void main(String[] args) {

        BigInteger a = new BigInteger("98765432101234567890");
        BigInteger b = new BigInteger("1234567890");

        System.out.println("BIG INTEGER");

        System.out.println("Largest: " + a.max(b));
        System.out.println("Addition: " + a.add(b));
        System.out.println("Subtraction: " + a.subtract(b));
        System.out.println("Multiplication: " + a.multiply(b));
        System.out.println("Division: " + a.divide(b));

        BigDecimal x = new BigDecimal("98765.4321");
        BigDecimal y = new BigDecimal("123.45");

        System.out.println("\nBIG DECIMAL");

        System.out.println("Largest: " + x.max(y));
        System.out.println("Addition: " + x.add(y));
        System.out.println("Subtraction: " + x.subtract(y));
        System.out.println("Multiplication: " + x.multiply(y));

        System.out.println("Division: " +
                x.divide(y, 4, RoundingMode.HALF_UP));
    }
}