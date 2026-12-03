package com.vcubelabtask;

public class GarbageCollectionEligibility {

    GarbageCollectionEligibility reference;

    public static void main(String[] args) {

        // 1. Assigning null
        GarbageCollectionEligibility obj1 =
                new GarbageCollectionEligibility();

        obj1 = null;

        // 2. Reassigning reference
        GarbageCollectionEligibility obj2 =
                new GarbageCollectionEligibility();

        GarbageCollectionEligibility obj3 =
                new GarbageCollectionEligibility();

        obj2 = obj3;

        // 3. Anonymous object
        new GarbageCollectionEligibility();

        // 4. Island of isolation
        GarbageCollectionEligibility obj4 =
                new GarbageCollectionEligibility();

        GarbageCollectionEligibility obj5 =
                new GarbageCollectionEligibility();

        obj4.reference = obj5;
        obj5.reference = obj4;

        obj4 = null;
        obj5 = null;

        System.out.println("Objects may be eligible for GC");

        System.gc();
    }
}