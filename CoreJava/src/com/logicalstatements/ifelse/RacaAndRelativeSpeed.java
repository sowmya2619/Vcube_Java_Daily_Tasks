package com.logicalstatements.ifelse;
/*Problem statement
Two runners, A and B, participate in a race of 1000 metres.

You are given:
- Runner A's speed in km/hr.
- Runner B's speed in km/hr.
- Total race distance in metres.
Write a Java program to determine the race result.
Conditions
1. If either speed or race distance is zero or negative, print Invalid Input.
2. If both runners have equal speeds, print Race Tie.
3. If A's speed is greater than B's speed, A wins.
4. Otherwise, B wins.
5. Calculate the time taken by both runners.
6. Calculate the time difference between them.
7. Determine whether the winner finishes more than 10 seconds ahead.
Case	Distance (m)	A speed (km/hr)	B speed (km/hr)	Expected result
1	1000	20	15	A wins, difference 60 sec
2	1000	15	20	B wins, difference 60 sec
3	1000	20	20	Race Tie
4	1000	10	20	B wins, difference 180 sec
5	1000	30	10	A wins, difference 240 sec
6	1000	20	19	A wins, difference 9.47 sec
7	1000	20	18	A wins, difference 20 sec
8	500	20	10	A wins, difference 90 sec
9	2000	40	20	A wins, difference 180 sec
10	100	10	10	Race Tie
11	1000	0	20	Invalid Input
12	1000	20	0	Invalid Input
13	0	20	15	Invalid Input
14	1000	-10	15	Invalid Input
15	1000	20	-15	Invalid Input*/
import java.util.Scanner;

public class RacaAndRelativeSpeed {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of a:");
		int a=(sc.nextInt()*8)/15;
		System.out.println("Enter value of b:");
		int b=(sc.nextInt()*8)/15;
		System.out.println("Enter distance in meters:");
		int dis=sc.nextInt();
		//int diskm=dis*15/8;
		if(a<0 && b<0) {
			System.out.println("Invalid Input");
		}
		else if(a==b) {
			System.out.println("Race Tie");
		}
		else if(a>b) {
			System.out.println("A wins");
		}
		else {
			System.out.println("B wins");
		}
		double timeA=dis/a;
		//System.out.println("time taken by A: "+timeA);
		double timeB=dis/b;
		//System.out.println("time taken by B: "+timeB);
		
		if(timeA>timeB) {
			double timeDiff=timeA-timeB;
			System.out.println("time difference : "+timeDiff);
		}
		else {
			double timeDiff=timeB-timeA;
			System.out.println("time difference : "+timeDiff);
		}
	}

}
