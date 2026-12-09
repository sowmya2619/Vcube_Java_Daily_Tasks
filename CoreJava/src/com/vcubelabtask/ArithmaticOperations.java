package com.vcubelabtask;


/*Write a Java Program take 4 methods with 
 *two arguments and every method do different arithmetic calculation , 
 *Each method Result should be passed
 *into first argument to its next method continue the process for all methods*/
public class ArithmaticOperations {
	int sum;
	int sub;
	int mul;
	int div;
	int mod;
	public static void main(String args[]) {
		ArithmaticOperations AO=new ArithmaticOperations();
		System.out.println(AO.add(10, 20));
		System.out.println(AO.sub(20));
		System.out.println(AO.mul(20));
		System.out.println(AO.div(20));
		System.out.println(AO.mod(20));
		
	}
	int add(int a,int b) {
		sum=a+b;
		return sum;
	}
	int sub(int b) {
		sub=this.sum-b;
		return sub;
	}
	int mul(int b) {
		mul=this.sub*b;
		return mul;
	}
	int div(int b) {
		div=this.mul/b;
		return div;
	}
	int mod(int b) {
		mod=this.mul%b;
		return mod;
	}
	
}

