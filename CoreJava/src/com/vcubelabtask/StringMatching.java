package com.vcubelabtask;

import java.util.Scanner;

/*
 * Store a hardcoded string "Java123".
 *  Take a string input and print "Access Granted" if both strings match.*/
public class StringMatching {
	public static void main(String[] args) {

//		String s3 = new String("Java");
//		String s5 = new String("Java");
//		String s8 = s3;
//		String s9 = s5;
//		System.out.println(s8 == s9);
//		String s6 = s3.intern();
//		String s7 = s5.intern();
//		System.out.println(s6== s7);


		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String1 to check with String 2: ");
		String s1 = sc.nextLine().intern();
		System.out.print("Enter String2 to check with String 1: ");
		String s2 = sc.nextLine().intern();
		if (s1 == s2) {
			System.out.println(s1 + " Strings are Matching " + s2);
		} else {
			System.out.println(s1 + " String Matching with " + s2);
		}
		String s3=new String("Java");
		
		
		System.out.println(s1==s3);
		System.out.println(s3==s2);
		//System.out.println(s1==s2);
		System.out.println(s1.equals(s3));
		String s4=s3.intern();
		System.out.println(s4);
		System.out.println(s3);
		System.out.println(s3==s4);
		System.out.println(s4==s2);
		
		/*
		 * 1. `Scanner.nextLine()` reads the input and returns a String object.
2. The returned String objects are not guaranteed to be stored in the String Pool.
3. When you enter the same value twice, two separate String objects may be created in Heap.
4. `==` compares references, not content.
5. Therefore, `s1 == s2` returns `false`.
6. `s1.equals(s2)` returns `true` because their contents are identical.
 this is what i understand but when i am trying to check condition using if(s1==s2)=> 
returning true before simply printing the s1==s2

SOLUTION:
- When you directly print s1 == s2, you get false.
- But when you use if (s1 == s2), you are getting the matching condition.
Here is the important point: if does not change the behaviour of the == operator.*/
	}

}
