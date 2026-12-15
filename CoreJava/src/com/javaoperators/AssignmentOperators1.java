package com.javaoperators;
//AssighnmentOperators are also known as CompoundOperators
public class AssignmentOperators1 {
	//=,+=,-=,*=,/=%=
	public static void main(String[] args) {
		int a=10;
		///a=a+2.4;//Compile time error because LHS consider as a variable and RHS consider as a value 
		//when we add the actual a with double value the RHS side will calculates and returns the Double 
		//so the double cannot convert into integer implicitly so it returns a compiletime error 
		//in such cases we use Assignment or compound Operators
		a+=2.5;//returns and a contains the 10+2.5 and stores integer value as 12
		System.out.println("a+=2.5 :"+a);
		a-=2.5;//12-2.5=round the double and performs the subtraction whether the decimal value is .1,.2 any other so res is 9c
		System.out.println("a-=2.5 :"+a);
		a*=2.7;//multiply with the decimal and returns the integer  value 
		System.out.println("a*=2.7 :"+a);
		a/=2.8;//divides with decimal and returns the integer value no round just returns exact integer value
		System.out.println("a/=2.8 :"+a);
		a%=3.5;
		System.out.println("a%=3.5 :"+a);
	}
	
	

}
