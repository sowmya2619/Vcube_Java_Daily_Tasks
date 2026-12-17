package com.javaoperators;
/*relational operators are also known as comparison operators
 * ==,!=,>,<,>=,<=*/
public class RelationalOp {

	public static void main(String[] args) {
		int a=10;
		int b= 10;
		int c=20;
		System.out.println(a==b);
		System.out.println(b==c);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a!=c);
		String s1="hello";
		String s2="hello";
		System.out.println(s1==s2);
		String s3=new String("hello");
		System.out.println(s2==s3);
		s3=s3.intern();//if we simply specify s3.intern() it returns from the string pool but
		//it dose not storing in that reference variable so it still returns the false 
		System.out.println(s3==s2);
		System.out.println(s1.equals(s3));
		

	}

}
