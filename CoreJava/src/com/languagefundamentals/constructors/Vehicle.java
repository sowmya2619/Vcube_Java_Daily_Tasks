package com.languagefundamentals.constructors;

/*
 * 3. Vehicle Registration System

Create a parent class Vehicle and child classes Car and Bike.

Requirements:
- Vehicle contains registration number and brand.
- Car contains seating capacity.
- Bike contains engine capacity.
- Use constructor chaining to initialize all fields.
- Display details of both vehicles.*/

public class Vehicle {
	
	public static void main(String[] args) {
		VehicleRegistrationSystem o1=new VehicleRegistrationSystem(0,"unknown");
		Car o2=new Car(4);
		o2.carInfo();
		Bike o3=new Bike("98bvu");
		o3.bikeInfo();
	}
	

}
class VehicleRegistrationSystem {
	Integer RegistrationNumber;
	String Brand;
	VehicleRegistrationSystem(Integer RegistrationNumber,String Brand){
		this.RegistrationNumber=RegistrationNumber;
		this.Brand=Brand;
	}
}
class Car extends VehicleRegistrationSystem{
	Integer SeatingCapacity;
	Car(Integer SeatingCapacity){
		super(101,"Audi");
		this.SeatingCapacity=SeatingCapacity;
	}
	void carInfo() {
		System.out.println("Car Registration Number :"+RegistrationNumber);
		System.out.println("Car Brand :"+Brand);
		System.out.println("Car SeatingCapacity :"+SeatingCapacity);
		System.out.println("-------------------------------");
	}
	
}
class Bike extends VehicleRegistrationSystem{
	String EngineCapacity;
	Bike(String EngineCapacity){
		super(201,"Honda");
		this.EngineCapacity=EngineCapacity;
	}
	void bikeInfo() {
		System.out.println("Bike RegistrationNumber :"+RegistrationNumber);
		System.out.println("Bike Brand :"+Brand);
		System.out.println("Bike Engine Capacity :"+EngineCapacity);
	}
	
}