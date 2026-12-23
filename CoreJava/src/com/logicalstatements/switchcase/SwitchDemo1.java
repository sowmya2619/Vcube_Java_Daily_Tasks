package com.logicalstatements.switchcase;

import java.util.Scanner;

public class SwitchDemo1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char c=sc.next().charAt(0);
		switch(c) {
		case 'a':
			if(c=='a'|| c=='A') {
			System.out.println("Vowel");
			}
			break;
		case 'e':
			if(c=='e'|| c=='E') {
			System.out.println("Vowel");
			}
			break;
		case 'i':
			if(c=='i'|| c=='I') {
			System.out.println("Vowel");
			}
			break;
		case 'o':
			if(c=='o'|| c=='O') {
			System.out.println("Vowel");
			}
			break;
		case 'u':
			if(c=='u'|| c=='U') {
			System.out.println("Vowel");
			}
			break;
		default:
			System.out.println("consonents");
			
		}
		
	}

}
