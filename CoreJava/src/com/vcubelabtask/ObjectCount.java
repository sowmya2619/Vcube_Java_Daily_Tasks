package com.vcubelabtask;

public class ObjectCount {

    static int count = 0;

    {
        count++;
    }

    public static void main(String[] args) {

        ObjectCount a = new ObjectCount();
        ObjectCount b = new ObjectCount();
        ObjectCount c = new ObjectCount();

        System.out.println("Count is: " + count);
    }
}