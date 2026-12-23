package com.logicalstatements.switchcase;

import java.util.Scanner;

public class SwitchDemo2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int i=sc.nextInt();
		switch(i) {
			case 1 ->{ System.out.print("hello");
			System.out.println("world");}
			case 2 -> System.out.println("hello world");
			case 3 -> System.out.println("world");
		}
	}

}
