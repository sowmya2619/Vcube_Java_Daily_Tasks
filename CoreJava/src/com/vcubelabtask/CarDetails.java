package com.vcubelabtask;
/*
 * Create a Car class with brand, model, and year. 
 * Create a 2-parameter constructor (brand, model) 
 * that calls a 3-parameter constructor (brand, model, 2026) using the this() keyword.
 */

public class CarDetails {
	String Brand;
	String Model;
	Integer year;
	CarDetails(String Brand,String Model,Integer year){
		this.Brand=Brand;
		this.Model=Model;
		this.year=year;
	}
	CarDetails(String Brand,String Model){
		this(Brand,Model,2026);
	}
	public static void main(String[] args) {
		CarDetails o1=new CarDetails("Toyota","Fortuner");
		o1.display();
	}
	void display() {
		System.out.println("Brand of the car :"+Brand);
		System.out.println("Model of the car :"+Model);
		System.out.println("Year of the car :"+year);
	}

}
