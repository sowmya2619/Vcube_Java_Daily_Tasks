package com.logicalstatements.ifelse;

import java.util.Scanner;

/*
 * ## **Question 4: Speed, Distance and Time – Train Problem**

Difficulty: Hard

### **Problem statement**

A train travels a certain distance at a given speed. Given:

- Train length (metres)
- Platform length (metres)
- Train speed (km/hr)

Write a Java program to determine the time required for the train to completely cross the platform.

### **Conditions**

1. If any input is zero or negative, print `Invalid Input`.
2. If train speed is less than 10 km/hr, print `Very Slow`.
3. If train speed is between 10 and 60 km/hr (inclusive), print `Normal Speed`.
4. If train speed is greater than 60 km/hr, print `High Speed`.
5. Calculate the time taken to cross the platform.

### **Formula**

Total distance:

\\[ D = \text{Train Length}+\text{Platform Length} \\]

Convert speed into metres per second:

\\[ S = \frac{\text{Speed}\times 5}{18} \\]

Time:

\\[ T = \frac{D}{S} \\]
Case	Train length	Platform length	Speed (km/hr)	Expected result
1	150	250	72	High Speed, 20 seconds
2	100	200	36	Normal Speed, 30 seconds
3	120	180	9	Very Slow, 120 seconds
4	200	300	60	Normal Speed, 30 seconds
5	200	300	61	High Speed, approximately 29.51 seconds
6	100	100	10	Normal Speed, 72 seconds
7	500	500	100	High Speed, 36 seconds
8	0	200	50	Invalid Input
9	150	-200	60	Invalid Input
10	150	200	0	Invalid Input
*/
public class SpeedDistanceAndTime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter TrainLength :");
		int trainLength=sc.nextInt();
		System.out.println("Enter PlatformLength :");
		int platformLength=sc.nextInt();
		System.out.println("Enter speed :");
		int speed=sc.nextInt();
		int speedsec=speed*8/15;
		double time=2*((trainLength+platformLength)/speedsec);
		if(trainLength<0 && platformLength<0 && speed<0) {
			System.out.println("Invalid Input");
		}
		else if(speed<10) {
			System.out.println("Very Slow");
		}
		else if(speed>10 && speed<=60) {
			System.out.println("Normal Speed");
		}
		else if(speed>60) {
			System.out.println("High Speed");
		}
		System.out.println("time taken to travel: "+time);

	}

}
