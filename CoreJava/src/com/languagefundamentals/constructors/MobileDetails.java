package com.languagefundamentals.constructors;

/*Create a Mobile class with brand, model and price. Use a parameterized constructor.*/
public class MobileDetails {
	String brand;
	String model;
	double price;
	MobileDetails(String brand,String model,double price){
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	public static void main(String[] args) {
		MobileDetails ob=new MobileDetails("VIVO","t3x5G",20000);
		ob.display();

	}
	void display() {
		System.out.println("brand os the mobille:"+brand);
		System.out.println("model of the mobile:"+model);
		System.out.println("price of the mobile:"+price);
	}

}
