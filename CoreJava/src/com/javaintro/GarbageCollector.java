package com.javaintro;

public class GarbageCollector {

	public static void main(String[] args) {
        System.out.println("Garbage Collector Program Started !!");

        GarbageCollector t1 = new GarbageCollector();
        GarbageCollector t2 = new GarbageCollector();
        GarbageCollector t3 = new GarbageCollector();

        // Printing object hash codes
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);

        // Making object 1 eligible for Garbage Collection
        t1 = null;

        // Reassigning reference t2 to object 3
        t2 = t3;

        System.out.println("After Reassigning:");

        System.out.println(t2);
        System.out.println(t3);

        System.out.println("Garbage Collector Program Ended !!");

        System.gc();

	}

}
