package com.logicalstatements.ifelse;

import java.util.Scanner;

/*Problem statement
You are given four integers: a, b, c, and d.

Find the second-largest distinct number among the four numbers.

If all four numbers are equal, print No second largest number.
Examples
Input (a, b, c, d)	Output
10, 40, 30, 20	30
50, 20, 50, 10	20
5, 5, 8, 8	5
-10, -20, -5, -15	-10
7, 7, 7, 7	No second largest number
100, 90, 80, 100	90
Constraints
1. Use only if-else statements.
2. Do not use arrays.
3. Do not use loops.
4. Do not use sorting.
5. Do not use Math.max() or Math.min().
6. Handle duplicate and negative values.*/
public class SecondLargestUsingFourNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		int largest=0;
		int seclargest=0;
		if(a>=b&&a>=c&&a>=d) {
			largest=a;
		}
		else if(b>=a&&b>=c&&b>=d) {
			largest=b;
		}
		else if(c>=a&&c>=b&&c>=d) {
			largest=c;
		}
		else {
			largest=d;
		}
		System.out.println("First largest :"+largest);
		// Step 2: Check a
        if (a <= largest) {
        	seclargest = a;
        }

        // Step 3: Check b
        if (b <= largest && b >=seclargest) {
            	seclargest = b;
        }

        // Step 4: Check c
        if (c <= largest && c >= seclargest ) {
            	seclargest = c;
        }

        // Step 5: Check d
        if (d <= largest && d >= seclargest) {
                seclargest = d;
        }
        System.out.println("Largest: " + largest);
		System.out.println("Second Largest :"+seclargest);

	}

}
