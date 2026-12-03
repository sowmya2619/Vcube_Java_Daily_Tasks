package com.vcubelabtask;

public class WrapperConversion {

    public static void main(String[] args) {

        Byte byteObj = Byte.valueOf((byte) 10);
        Short shortObj = Short.valueOf((short) 20);
        Integer integerObj = Integer.valueOf(30);
        Long longObj = Long.valueOf(40L);
        Float floatObj = Float.valueOf(50.5f);
        Double doubleObj = Double.valueOf(60.5);
        Character charObj = Character.valueOf('A');
        Boolean booleanObj = Boolean.valueOf(true);

        byte b = byteObj;
        short s = shortObj;
        int i = integerObj;
        long l = longObj;
        float f = floatObj;
        double d = doubleObj;
        char c = charObj;
        boolean bool = booleanObj;

        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bool);
    }
}